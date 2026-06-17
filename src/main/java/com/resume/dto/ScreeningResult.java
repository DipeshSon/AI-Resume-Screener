package com.resume.dto;

public record ScreeningResult(
        Integer score,
        String missingSkills,
        String suggestions
) {
}