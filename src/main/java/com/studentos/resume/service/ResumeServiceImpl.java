package com.studentos.resume.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.studentos.project.entity.Project;
import com.studentos.project.repository.ProjectRepository;
import com.studentos.resume.dto.ResumeResponse;
import com.studentos.skill.entity.Skill;
import com.studentos.skill.repository.SkillRepository;
import com.studentos.user.entity.User;
import com.studentos.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import java.io.ByteArrayOutputStream;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.pdf.PdfWriter;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl
        implements ResumeService {

    private final UserRepository
            userRepository;

    private final SkillRepository
            skillRepository;

    private final ProjectRepository
            projectRepository;

    @Override
    public ResumeResponse
    generateResume(
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        List<String> skills =
                skillRepository
                        .findByUserId(
                                user.getId())
                        .stream()
                        .map(
                                Skill::getSkillName)
                        .distinct()
                        .collect(
                                Collectors.toList());

        List<String> projects =
                projectRepository
                        .findByUserId(
                                user.getId())
                        .stream()
                        .map(
                                Project::getTitle)
                        .distinct()
                        .collect(
                                Collectors.toList());

        String summary =
                "Enthusiastic "
                        + user.getDreamRole()
                        + " with knowledge in "
                        + String.join(
                                ", ",
                                skills)
                        + ". Passionate about building real-world projects and continuously improving technical skills.";

        return ResumeResponse
                .builder()
                .fullName(
                        user.getFullName())
                .email(
                        user.getEmail())
                .degreeName(
                        user.getDegreeName())
                .dreamRole(
                        user.getDreamRole())
                .skills(
                        skills)
                .projects(
                        projects)
                .summary(
                        summary)
                .build();
    }
    
    @Override
    public byte[] generateResumePdf(
            String email) {

        ResumeResponse resume =
                generateResume(
                        email);

        try {

            Document document =
                    new Document();

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            PdfWriter.getInstance(
                    document,
                    outputStream);

            document.open();

            Font heading =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            18);

            Font normal =
                    FontFactory.getFont(
                            FontFactory.HELVETICA,
                            12);

            Font titleFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            22);
            Paragraph name =
                    new Paragraph(
                            resume.getFullName(),
                            titleFont);

            name.setAlignment(
                    Paragraph.ALIGN_CENTER);

            document.add(name);

            Paragraph role =
                    new Paragraph(
                            resume.getDreamRole(),
                            heading);

            role.setAlignment(
                    Paragraph.ALIGN_CENTER);

            document.add(role);

            Paragraph emailParagraph =
                    new Paragraph(
                            resume.getEmail(),
                            normal);

            emailParagraph.setAlignment(
                    Paragraph.ALIGN_CENTER);

            document.add(
                    emailParagraph);
            
            Paragraph degreeParagraph =
                    new Paragraph(
                            resume.getDegreeName(),
                            normal);

            degreeParagraph.setAlignment(
                    Paragraph.ALIGN_CENTER);

            document.add(
                    degreeParagraph);
            
            document.add(
                    new Paragraph(" "));

           
            document.add(
                    new Paragraph(
                            "------------------------------------------------"));

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "PROFESSIONAL SUMMARY",
                            heading));

            document.add(
                    new Paragraph(
                            resume.getSummary(),
                            normal));

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "SKILLS",
                            heading));

            for (String skill :
                    resume.getSkills()) {

                document.add(
                        new Paragraph(
                        		"\u2022 " + skill,
                                normal));
            }

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "PROJECTS",
                            heading));
            
            for (String project :
                    resume.getProjects()) {

                document.add(
                        new Paragraph(
                        		"\u2022 " + project,
                                normal));
            }
            
            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "EDUCATION",
                            heading));

            document.add(
                    new Paragraph(
                            resume.getDegreeName(),
                            normal));
            
            document.add(
                    new Paragraph(" "));
            
            

            document.add(
                    new Paragraph(
                            "------------------------------------------------"));

            document.add(
                    new Paragraph(
                            "Generated by StudentOS",
                            normal));

            document.close();

            return outputStream
                    .toByteArray();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error generating PDF",
                    e);
        }
    }
}