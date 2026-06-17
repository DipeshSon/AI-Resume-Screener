package com.resume.service;

import com.resume.dto.InterviewRequest;
import com.resume.entity.Interview;
import com.resume.repository.InterviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.resume.entity.Candidate;

import java.util.List;

@Service
public class InterviewService {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private EmailService emailService;


    @Autowired
    private InterviewRepository repository;

    public Interview scheduleInterview(
            InterviewRequest request) {

        Interview interview =
                new Interview();

        interview.setCandidateId(
                request.candidateId());

        interview.setInterviewer(
                request.interviewer());

        interview.setInterviewDate(
                request.interviewDate());

        interview.setInterviewType(
                request.interviewType());

        interview.setStatus(
                "SCHEDULED");

        Interview savedInterview =
                repository.save(interview);

        Candidate candidate =
                candidateService.getCandidateById(
                        request.candidateId());

        emailService.sendInterviewMail(
                candidate.getEmail(),
                candidate.getName(),
                request.interviewer(),
                request.interviewDate().toString(),
                request.interviewType()
        );

        return savedInterview;
    }

    public List<Interview> getAllInterviews() {
        return repository.findAll();
    }

    public List<Interview> getCandidateInterviews(
            Long candidateId) {

        return repository.findByCandidateId(
                candidateId);
    }
}