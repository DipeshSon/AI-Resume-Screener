package com.resume.controller;

import com.resume.dto.ScreeningRequest;
import com.resume.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.resume.entity.ScreeningResultEntity;
import com.resume.repository.ScreeningResultRepository;

import java.util.List;

import com.resume.service.CandidateService;
import com.resume.entity.Candidate;
import com.resume.dto.ScreenCandidateRequest;
import com.resume.dto.ScreeningResult;

@RestController
@RequestMapping("/screen")
public class ScreeningController {

    @Autowired
    private AIService aiService;


    @Autowired
    private ScreeningResultRepository screeningResultRepository;

    @Autowired
    private CandidateService candidateService;



    @PostMapping
    public ScreeningResult screenResume(
            @RequestBody ScreeningRequest request) {

        ScreeningResult result =
                aiService.analyzeResume(
                        request.jobDescription(),
                        request.resumeText()
                );

        ScreeningResultEntity entity =
                new ScreeningResultEntity();

        entity.setScore(result.score());
        entity.setMissingSkills(
                result.missingSkills());

        entity.setSuggestions(
                result.suggestions());

        screeningResultRepository.save(entity);

        return result;
    }


    @PostMapping("/candidate")
    public Candidate screenCandidate(
            @RequestBody ScreenCandidateRequest request) {

        Candidate candidate =
                candidateService.getCandidateById(
                        request.candidateId());

        ScreeningResult result =
                aiService.analyzeResume(
                        request.jobDescription(),
                        candidate.getResumeText());

        ScreeningResultEntity entity =
                new ScreeningResultEntity();

        entity.setScore(result.score());
        entity.setMissingSkills(
                result.missingSkills());

        entity.setSuggestions(
                result.suggestions());

        screeningResultRepository.save(entity);

        return candidateService.updateScreeningResult(
                candidate.getId(),
                result.score(),
                result.missingSkills(),
                result.suggestions());
    }
}