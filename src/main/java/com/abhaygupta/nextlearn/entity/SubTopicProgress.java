package com.abhaygupta.nextlearn.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
public class SubTopicProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subtopic_id", nullable = false)
    private SubTopic subtopic;

    private boolean completed;
    private LocalDateTime completedAt;

    public SubTopicProgress(User user, SubTopic subtopic) {
        this.user = user;
        this.subtopic = subtopic;
        this.completed = true;
        this.completedAt = LocalDateTime.now();
    }
}
