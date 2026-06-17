package com.resume.dto;

public record DashboardResponse(
        Long totalCandidates,
        Double averageScore,
        Long selectedCandidates
) {
}