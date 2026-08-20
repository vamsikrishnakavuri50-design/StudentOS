package com.studentos.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentos.project.entity.Project;

@Repository
public interface ProjectRepository
        extends JpaRepository<
        Project,
        Long> {

    List<Project>
    findByUserId(
            Long userId);

    long countByUserId(
            Long userId);

    long countByUserIdAndStatus(
            Long userId,
            String status);
    
    boolean existsByUserIdAndTitleIgnoreCase(
            Long userId,
            String title);
}