package com.studentos.project.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.studentos.user.entity.User;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "projects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String techStack;

    private String difficulty;

    private String status;

    private String githubLink;

    private LocalDate startDate;

    private LocalDate completionDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @ManyToOne(
            fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_id")
    private User user;

    @PrePersist
    public void prePersist() {

        createdAt =
                LocalDateTime.now();

        updatedAt =
                LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {

        updatedAt =
                LocalDateTime.now();
    }
}