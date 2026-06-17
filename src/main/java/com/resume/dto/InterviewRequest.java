package com.resume.dto;

import java.time.LocalDateTime;

public record InterviewRequest(

        Long candidateId,

        String interviewer,

        LocalDateTime interviewDate,

        String interviewType

) {}