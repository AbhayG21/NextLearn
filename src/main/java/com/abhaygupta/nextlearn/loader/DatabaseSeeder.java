package com.abhaygupta.nextlearn.loader;


import com.abhaygupta.nextlearn.entity.Course;
import com.abhaygupta.nextlearn.entity.SubTopic;
import com.abhaygupta.nextlearn.entity.Topic;
import com.abhaygupta.nextlearn.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final CourseRepository courseRepository;
    private final ObjectMapper objectMapper;

    public DatabaseSeeder(CourseRepository courseRepository, ObjectMapper objectMapper){
        this.courseRepository = courseRepository;
        this.objectMapper = objectMapper;
    }
    @Override
    public void run(String... args) throws Exception {
        if (courseRepository.count() > 0){
            System.out.println("✅ Database already seeded. Skipping.");
            return;
        }
        try{
            System.out.println("⏳ Seeding database from JSON...");
            InputStream inputStream = TypeReference.class.getResourceAsStream("/data/courses.json");
            JsonNode rootNode = objectMapper.readTree(inputStream);
            JsonNode coursesNode = rootNode.get("courses");

            // Convert that array node into List<Course>
            List<Course> courses = objectMapper.readerFor(new TypeReference<List<Course>>(){}).readValue(coursesNode);

            for (Course course : courses) {
                if (course.getTopics() != null) {
                    for (Topic topic : course.getTopics()) {
                        topic.setCourse(course);
                        if (topic.getSubtopics() != null) {
                            for (SubTopic subtopic : topic.getSubtopics()) {
                                subtopic.setTopic(topic);
                            }
                        }
                    }
                }
            }
            courseRepository.saveAll(courses);
            System.out.println("✅ Seeding completed. Added " + courses.size() + " courses.");

        }catch (Exception e){
            System.err.println("❌ Failed to seed database: " + e.getMessage());
        }
    }
}
