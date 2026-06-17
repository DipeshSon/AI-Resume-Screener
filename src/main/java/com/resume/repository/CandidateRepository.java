package com.resume.repository;

import com.resume.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidateRepository
        extends JpaRepository<Candidate, Long> {

    List<Candidate> findByScoreGreaterThanEqual(Integer score);
    List<Candidate> findAllByOrderByScoreDesc();
    long countByScoreGreaterThanEqual(Integer score);
    long countByStatus(String status);

}