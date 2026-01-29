package com.abhaygupta.nextlearn.controller;

import com.abhaygupta.nextlearn.service.impl.LearningService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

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
}
