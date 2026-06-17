

package com.resume.dto;

public record ScreeningResponse(
        Integer score,
        String missingSkills,
        String suggestions
) {
}