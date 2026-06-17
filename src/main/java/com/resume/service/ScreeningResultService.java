package com.resume.service;

import com.resume.entity.ScreeningResultEntity;
import com.resume.repository.ScreeningResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreeningResultService {

    @Autowired
    private ScreeningResultRepository repository;

    public List<ScreeningResultEntity> getAll() {
        return repository.findAll();
    }
}