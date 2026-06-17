package com.resume.repository;

import com.resume.entity.InterviewFeedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewFeedbackRepository
        extends JpaRepository<InterviewFeedback, Long> {

    List<InterviewFeedback> findByInterviewId(
            Long interviewId);
}