package com.studentos.syllabus.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.studentos.syllabus.dto.ManualSyllabusRequest;
import com.studentos.syllabus.dto.SyllabusResponse;

public interface SyllabusService {

    SyllabusResponse createManualSyllabus(
            ManualSyllabusRequest request,
            String email);

    SyllabusResponse uploadPdfSyllabus(
            MultipartFile file,
            String email);

    SyllabusResponse uploadImageSyllabus(
            List<MultipartFile> images,
            String email);

    List<SyllabusResponse> getUserSyllabuses(
            String email);

    SyllabusResponse getSyllabusById(
            Long syllabusId,
            String email);

    void deleteSyllabus(
            Long syllabusId,
            String email);
}