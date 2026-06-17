package com.resume.repository;

import com.resume.entity.ScreeningResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScreeningResultRepository
        extends JpaRepository<ScreeningResultEntity, Long> {
}