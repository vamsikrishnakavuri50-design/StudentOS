package com.studentos.syllabus.repository;

import com.studentos.syllabus.entity.Syllabus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SyllabusRepository
        extends JpaRepository<Syllabus, Long> {

    List<Syllabus> findByUserId(Long userId);
}