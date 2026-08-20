package com.studentos.syllabus.repository;

import com.studentos.syllabus.entity.Unit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UnitRepository
        extends JpaRepository<Unit, Long> {

    List<Unit> findBySubjectId(Long subjectId);
}