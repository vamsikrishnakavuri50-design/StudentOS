package com.studentos.syllabus.repository;

import com.studentos.syllabus.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubjectRepository
        extends JpaRepository<Subject, Long> {

    List<Subject> findBySyllabusId(Long syllabusId);
}