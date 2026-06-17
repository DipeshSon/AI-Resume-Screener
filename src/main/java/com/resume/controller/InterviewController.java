package com.resume.controller;

import com.resume.dto.InterviewRequest;
import com.resume.entity.Interview;
import com.resume.service.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/interview")
public class InterviewController {

    @Autowired
    private InterviewService service;

    @PostMapping
    public Interview scheduleInterview(
            @RequestBody InterviewRequest request) {

        return service.scheduleInterview(
                request);
    }

    @GetMapping
    public List<Interview> getAllInterviews() {

        return service.getAllInterviews();
    }

    @GetMapping("/candidate/{candidateId}")
    public List<Interview> getCandidateInterviews(
            @PathVariable Long candidateId) {

        return service.getCandidateInterviews(
                candidateId);
    }
}