package com.resume.dto;

public record InterviewFeedbackRequest(

        Long interviewId,

        Integer rating,

        String comments,

        String recommendation

) {}