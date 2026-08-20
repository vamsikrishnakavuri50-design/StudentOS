package com.studentos.skill.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentos.skill.entity.Skill;

@Repository
public interface SkillRepository
        extends JpaRepository<
        Skill,
        Long> {

    List<Skill>
    findByUserId(Long userId);
    
    long countByUserId(Long userId);
    
    long countByUserIdAndSkillLevel(
            Long userId,
            String skillLevel);
    
    long countByUserIdAndCompleted(
            Long userId,
            Boolean completed);
    
    boolean existsByUserIdAndSkillNameIgnoreCase(
            Long userId,
            String skillName);
}
    