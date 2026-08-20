package com.studentos.resume.service;

import com.studentos.resume.dto.ResumeResponse;

public interface ResumeService {

    ResumeResponse generateResume(
            String email);
    
    byte[] generateResumePdf(
            String email);
}