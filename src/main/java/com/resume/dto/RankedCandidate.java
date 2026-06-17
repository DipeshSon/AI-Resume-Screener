package com.resume.dto;

public record RankedCandidate(
        Long id,
        String name,
        Integer score
) {}