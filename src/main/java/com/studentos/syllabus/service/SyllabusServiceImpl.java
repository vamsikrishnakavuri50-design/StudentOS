package com.studentos.syllabus.service;

import com.studentos.syllabus.dto.ManualSyllabusRequest;
import com.studentos.syllabus.dto.SubjectRequest;
import com.studentos.syllabus.dto.SubjectResponse;
import com.studentos.syllabus.dto.SyllabusResponse;
import com.studentos.syllabus.dto.UnitRequest;
import com.studentos.syllabus.dto.UnitResponse;
import com.studentos.syllabus.entity.Subject;
import com.studentos.syllabus.entity.Syllabus;
import com.studentos.syllabus.entity.Unit;
import com.studentos.syllabus.repository.SubjectRepository;
import com.studentos.syllabus.repository.SyllabusRepository;
import com.studentos.syllabus.repository.UnitRepository;
import com.studentos.user.entity.User;
import com.studentos.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SyllabusServiceImpl implements SyllabusService {

    private final SyllabusRepository syllabusRepository;

    private final SubjectRepository subjectRepository;

    private final UnitRepository unitRepository;

    private final UserRepository userRepository;

    @Override
    public SyllabusResponse createManualSyllabus(
            ManualSyllabusRequest request,
            String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Syllabus syllabus = Syllabus.builder()
                .title(request.getTitle())
                .uploadType("MANUAL")
                .uploadedAt(LocalDateTime.now())
                .user(user)
                .build();

        syllabus = syllabusRepository.save(syllabus);

        for (SubjectRequest subjectRequest : request.getSubjects()) {

            Subject subject = Subject.builder()
                    .subjectName(subjectRequest.getSubjectName())
                    .subjectCode(subjectRequest.getSubjectCode())
                    .credits(subjectRequest.getCredits())
                    .syllabus(syllabus)
                    .build();

            subject = subjectRepository.save(subject);

            if (subjectRequest.getUnits() != null) {

                for (UnitRequest unitRequest : subjectRequest.getUnits()) {

                    Unit unit = Unit.builder()
                            .unitNumber(unitRequest.getUnitNumber())
                            .title(unitRequest.getTitle())
                            .topics(unitRequest.getTopics())
                            .subject(subject)
                            .build();

                    unitRepository.save(unit);
                }
            }
        }

        return mapSyllabus(syllabus);
    }

    @Override
    public List<SyllabusResponse> getUserSyllabuses(
            String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return syllabusRepository.findByUserId(user.getId())
                .stream()
                .map(this::mapSyllabus)
                .collect(Collectors.toList());
    }

    @Override
    public SyllabusResponse getSyllabusById(
            Long syllabusId,
            String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Syllabus syllabus = syllabusRepository
                .findById(syllabusId)
                .orElseThrow(() ->
                        new RuntimeException("Syllabus not found"));

        if (!syllabus.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not authorized to access this syllabus.");
        }

        return mapSyllabus(syllabus);
    }

    @Override
    public void deleteSyllabus(
            Long syllabusId,
            String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Syllabus syllabus = syllabusRepository
                .findById(syllabusId)
                .orElseThrow(() ->
                        new RuntimeException("Syllabus not found"));

        if (!syllabus.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not authorized to delete this syllabus.");
        }

        syllabusRepository.delete(syllabus);
    }

    @Override
    public SyllabusResponse uploadPdfSyllabus(
            MultipartFile file,
            String email) {

        throw new UnsupportedOperationException(
                "PDF Upload Coming Soon");
    }

    @Override
    public SyllabusResponse uploadImageSyllabus(
            List<MultipartFile> images,
            String email) {

        throw new UnsupportedOperationException(
                "Image Upload Coming Soon");
    }

    // ===========================
    // DTO Mapping Methods
    // ===========================

    private SyllabusResponse mapSyllabus(Syllabus syllabus) {

        List<SubjectResponse> subjectResponses =
                subjectRepository.findBySyllabusId(syllabus.getId())
                        .stream()
                        .map(this::mapSubject)
                        .collect(Collectors.toList());

        return SyllabusResponse.builder()
                .id(syllabus.getId())
                .title(syllabus.getTitle())
                .uploadType(syllabus.getUploadType())
                .uploadedAt(syllabus.getUploadedAt())
                .subjects(subjectResponses)
                .build();
    }

    private SubjectResponse mapSubject(Subject subject) {

        List<UnitResponse> unitResponses =
                unitRepository.findBySubjectId(subject.getId())
                        .stream()
                        .map(this::mapUnit)
                        .collect(Collectors.toList());

        return SubjectResponse.builder()
                .id(subject.getId())
                .subjectName(subject.getSubjectName())
                .subjectCode(subject.getSubjectCode())
                .credits(subject.getCredits())
                .units(unitResponses)
                .build();
    }

    private UnitResponse mapUnit(Unit unit) {

        return UnitResponse.builder()
                .id(unit.getId())
                .unitNumber(unit.getUnitNumber())
                .title(unit.getTitle())
                .topics(unit.getTopics())
                .build();
    }
}