package com.studentos.user.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

import com.studentos.project.entity.Project;
import com.studentos.roadmap.entity.Roadmap;
import com.studentos.skill.entity.Skill;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String educationType;

    private String degreeName;

    private Integer year;

    private String semester;

    private String dreamRole;
    
    private String role;

    private Boolean enabled;
    
    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL)
    private List<Skill> skills;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    
    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL)
    private List<Project> projects;
    
    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL)
    private List<Roadmap> roadmaps;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}