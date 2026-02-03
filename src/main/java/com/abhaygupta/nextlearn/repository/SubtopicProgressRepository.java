package com.abhaygupta.nextlearn.repository;

import com.abhaygupta.nextlearn.entity.SubTopic;
import com.abhaygupta.nextlearn.entity.SubTopicProgress;
import com.abhaygupta.nextlearn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SubtopicProgressRepository extends JpaRepository<SubTopicProgress, Long> {

    boolean existsByUserAndSubtopic(User user, SubTopic subtopic);

    @Query("SELECT COUNT(sp) FROM SubTopicProgress sp WHERE sp.user = :user AND sp.subtopic.topic.course.id = :courseId")
    Long countCompletedSubtopics(@Param("user") User user, @Param("courseId") String courseId);
}
