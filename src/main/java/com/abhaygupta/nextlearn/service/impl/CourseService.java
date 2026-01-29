package com.abhaygupta.nextlearn.service.impl;

import com.abhaygupta.nextlearn.entity.Course;
import com.abhaygupta.nextlearn.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }
    public List<Course> searchCourses(String query) {

        if (query == null || query.isBlank()) {
            return courseRepository.findAll();
        }
        return courseRepository.searchCourses(query);
    }

    public Course getCourseById(String id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }
}
