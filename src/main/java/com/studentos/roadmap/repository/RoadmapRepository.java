package com.studentos.roadmap.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentos.roadmap.entity.Roadmap;

@Repository
public interface RoadmapRepository
        extends JpaRepository<
        Roadmap,
        Long> {

    List<Roadmap>
    findByUserIdOrderBySequenceOrder(
            Long userId);

    long countByUserId(
            Long userId);

    long countByUserIdAndCompleted(
            Long userId,
            Boolean completed);
}