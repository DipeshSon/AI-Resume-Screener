package com.resume.service;

import com.resume.dto.InterviewFeedbackRequest;
import com.resume.entity.Candidate;
import com.resume.entity.Interview;
import com.resume.entity.InterviewFeedback;
import com.resume.repository.InterviewFeedbackRepository;
import com.resume.repository.InterviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewFeedbackService {

    @Autowired
    private InterviewFeedbackRepository repository;

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private EmailService emailService;

    public InterviewFeedback saveFeedback(
            InterviewFeedbackRequest request) {

        InterviewFeedback feedback =
                new InterviewFeedback();

        feedback.setInterviewId(
                request.interviewId());

        feedback.setRating(
                request.rating());

        feedback.setComments(
                request.comments());

        feedback.setRecommendation(
                request.recommendation());

        InterviewFeedback savedFeedback =
                repository.save(feedback);

        Interview interview =
                interviewRepository.findById(
                                request.interviewId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Interview Not Found"));

        Candidate candidate =
                candidateService.getCandidateById(
                        interview.getCandidateId());

        if ("SELECTED".equalsIgnoreCase(
                request.recommendation())) {

            candidateService.updateStatus(
                    candidate.getId(),
                    "SELECTED");

            emailService.sendSelectionMail(
                    candidate.getEmail(),
                    candidate.getName());

        } else if ("REJECTED".equalsIgnoreCase(
                request.recommendation())) {

            candidateService.updateStatus(
                    candidate.getId(),
                    "REJECTED");

            emailService.sendRejectionMail(
                    candidate.getEmail(),
                    candidate.getName());
        }

        return savedFeedback;
    }

    public List<InterviewFeedback> getAllFeedback() {

        return repository.findAll();
    }
}