package com.abhaygupta.nextlearn.dto.course;

import lombok.Data;

@Data
public class EnrolledCourseDto {
    private String courseId;
    private String title;
    private String description;
    private int progressPercentage;

    public EnrolledCourseDto(String courseId, String title, String description, int progressPercentage) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.progressPercentage = progressPercentage;
    }
}
