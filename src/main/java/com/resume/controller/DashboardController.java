package com.resume.controller;

import com.resume.dto.DashboardResponse;
import com.resume.repository.CandidateRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final CandidateRepository repository;

    public DashboardController(
            CandidateRepository repository) {

        this.repository = repository;
    }

    @GetMapping
    public DashboardResponse dashboard() {

        long total =
                repository.count();

        double avg =
                repository.findAll()
                        .stream()
                        .mapToInt(c -> c.getScore())
                        .average()
                        .orElse(0);

        long shortlisted =
                repository.findAll()
                        .stream()
                        .filter(c -> c.getScore() >= 70)
                        .count();

        return new DashboardResponse(
                total,
                avg,
                shortlisted
        );
    }
}