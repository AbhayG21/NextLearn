package com.abhaygupta.nextlearn.repository;

import com.abhaygupta.nextlearn.entity.Course;
import com.abhaygupta.nextlearn.entity.Enrollment;
import com.abhaygupta.nextlearn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {
    // SELECT count(*) > 0 FROM enrollment WHERE user_id = ? AND course_id = ?
    boolean existsByUserAndCourse(User user, Course course);

    // SELECT * FROM enrollment WHERE user_id = ?
    List<Enrollment> findByUser(User user);
}
