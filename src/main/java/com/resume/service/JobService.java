package com.resume.service;

import com.resume.dto.JobRequest;
import com.resume.entity.Job;
import com.resume.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository repository;

    public Job saveJob(JobRequest request) {

        Job job = new Job();

        job.setTitle(request.getTitle());
        job.setDepartment(request.getDepartment());
        job.setLocation(request.getLocation());
        job.setDescription(request.getDescription());

        return repository.save(job);
    }

    public List<Job> getAllJobs() {
        return repository.findAll();
    }

    public Job getJobById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job Not Found"));
    }

    public String deleteJob(Long id) {

        repository.deleteById(id);

        return "Job Deleted Successfully";
    }
}