package com.resume.dto;

public record ResumeScreeningRequest(
        String name,
        String email,
        String jobDescription
) {
}