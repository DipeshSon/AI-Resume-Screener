package com.resume.controller;

import com.resume.dto.InterviewFeedbackRequest;
import com.resume.entity.InterviewFeedback;
import com.resume.service.InterviewFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feedback")
public class InterviewFeedbackController {

    @Autowired
    private InterviewFeedbackService service;

    @PostMapping
    public InterviewFeedback saveFeedback(
            @RequestBody InterviewFeedbackRequest request) {

        return service.saveFeedback(request);
    }

    @GetMapping
    public List<InterviewFeedback> getAllFeedback() {

        return service.getAllFeedback();
    }
}