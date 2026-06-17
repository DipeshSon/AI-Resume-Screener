package com.resume.controller;

import com.resume.dto.JobRequest;
import com.resume.entity.Job;
import com.resume.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService service;

    @PostMapping
    public Job saveJob(
            @RequestBody JobRequest request) {

        return service.saveJob(request);
    }

    @GetMapping
    public List<Job> getAllJobs() {

        return service.getAllJobs();
    }

    @GetMapping("/{id}")
    public Job getJobById(
            @PathVariable Long id) {

        return service.getJobById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteJob(
            @PathVariable Long id) {

        return service.deleteJob(id);
    }
}