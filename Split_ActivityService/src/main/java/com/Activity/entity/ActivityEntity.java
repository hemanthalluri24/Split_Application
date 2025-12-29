package com.Activity.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "activities")
@Data
public class ActivityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long activityId;

    private Long groupId;

    private Long actorUserId;

    private String actionType; // ADDED_EXPENSE, SETTLED

    private String description;

    private LocalDateTime createdAt = LocalDateTime.now();
}

