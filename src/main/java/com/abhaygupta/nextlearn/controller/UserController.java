package com.abhaygupta.nextlearn.controller;

import com.abhaygupta.nextlearn.dto.course.EnrolledCourseDto;
import com.abhaygupta.nextlearn.service.impl.LearningService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final LearningService learningService;

    public UserController(LearningService learningService) {
        this.learningService = learningService;
    }

    @PostMapping("/enroll/{courseId}")
    public ResponseEntity<String> enrollUser(@PathVariable String courseId, Principal principal) {
        try {
            learningService.enrollUser(principal.getName(), courseId);

            return ResponseEntity.ok("Successfully enrolled in course: " + courseId);
        }catch (Exception e){
            return ResponseEntity.ok(e.getMessage());
        }
    }

    @PostMapping("/progress/{subtopicId}")
    public ResponseEntity<String> markComplete(@PathVariable String subtopicId, Principal principal) {
        learningService.markSubtopicAsCompleted(principal.getName(), subtopicId);
        return ResponseEntity.ok("Progress saved");
    }

    @GetMapping("/dashboard")
    public ResponseEntity<List<EnrolledCourseDto>> getDashboard(Principal principal) {
        return ResponseEntity.ok(learningService.getUserDashboard(principal.getName()));
    }
}
