package com.abhaygupta.nextlearn.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class SubTopic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne
    @JoinColumn(name = "topic_id")
    private Topic topic;
}
