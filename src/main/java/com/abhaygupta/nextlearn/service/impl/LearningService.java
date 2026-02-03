package com.abhaygupta.nextlearn.service.impl;

import com.abhaygupta.nextlearn.dto.course.EnrolledCourseDto;
import com.abhaygupta.nextlearn.entity.*;
import com.abhaygupta.nextlearn.exception.ResourceNotFoundException;
import com.abhaygupta.nextlearn.repository.*;
import jakarta.transaction.Transactional;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LearningService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final SubtopicProgressRepository progressRepository;
    private final SubTopicRepository subTopicRepository;

    public LearningService(EnrollmentRepository enrollmentRepository, CourseRepository courseRepository, UserRepository userRepository, SubtopicProgressRepository progressRepository, SubTopicRepository subTopicRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
        this.progressRepository = progressRepository;
        this.subTopicRepository = subTopicRepository;
    }

    @Transactional
    public void enrollUser(String email, String courseId) throws BadRequestException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));
        if (enrollmentRepository.existsByUserAndCourse(user, course)) {
            throw new BadRequestException("You are already enrolled in this course");
        }
        Enrollment enrollment = new Enrollment(user, course);
        enrollmentRepository.save(enrollment);
    }

    @Transactional
    public void markSubtopicAsCompleted(String email, String subtopicId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        SubTopic subTopic = subTopicRepository.findById(subtopicId)
                .orElseThrow(() -> new ResourceNotFoundException("Subtopic not found"));

        if (!progressRepository.existsByUserAndSubtopic(user, subTopic)) {
            SubTopicProgress progress = new SubTopicProgress(user, subTopic);
            progressRepository.save(progress);
        }
    }

    public List<EnrolledCourseDto> getUserDashboard(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        List<Enrollment> enrollments = enrollmentRepository.findByUser(user);
        List<EnrolledCourseDto> dashboard = new ArrayList<>();

        for (Enrollment enrollment : enrollments) {
            Course course = enrollment.getCourse();

            long totalSubtopics = course.getTopics().stream()
                    .mapToLong(topic -> topic.getSubtopics().size())
                    .sum();

            long completedCount = progressRepository.countCompletedSubtopics(user, course.getId());

            int percentage = (totalSubtopics == 0) ? 0 : (int) ((completedCount * 100) / totalSubtopics);

            dashboard.add(new EnrolledCourseDto(course.getId(), course.getTitle(), course.getDescription(), percentage));
        }
        return dashboard;
    }
}
