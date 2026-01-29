package com.abhaygupta.nextlearn.service.impl;

import com.abhaygupta.nextlearn.entity.Course;
import com.abhaygupta.nextlearn.entity.Enrollment;
import com.abhaygupta.nextlearn.entity.User;
import com.abhaygupta.nextlearn.exception.ResourceNotFoundException;
import com.abhaygupta.nextlearn.repository.CourseRepository;
import com.abhaygupta.nextlearn.repository.EnrollmentRepository;
import com.abhaygupta.nextlearn.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

@Service
public class LearningService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public LearningService(EnrollmentRepository enrollmentRepository, CourseRepository courseRepository, UserRepository userRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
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
}
