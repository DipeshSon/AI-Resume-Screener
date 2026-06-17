package com.resume.dto;

public record DashboardChartsResponse(
        long selected,
        long rejected,
        long pending
) {}