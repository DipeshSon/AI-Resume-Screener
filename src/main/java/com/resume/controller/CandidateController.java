package com.resume.controller;

import com.resume.dto.CandidateRequest;
import com.resume.entity.Candidate;
import com.resume.service.EmailService;
import com.resume.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.resume.dto.StatusRequest;
import com.resume.dto.NotesRequest;

import com.resume.service.ReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;


import java.util.List;
import com.resume.dto.DashboardResponse;
import com.resume.dto.RankedCandidate;
import com.resume.dto.DashboardChartsResponse;

@RestController
@RequestMapping("/candidate")
public class CandidateController {

    @Autowired
    private CandidateService service;

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private ReportService reportService;

    @PostMapping
    public Candidate saveCandidate(
            @RequestBody CandidateRequest request) {

        return service.saveCandidate(request);
    }

    @Autowired
    private EmailService emailService;

    @PostMapping("/send-mail/{id}")
    public String sendMail(
            @PathVariable Long id) {

        Candidate candidate =
                service.getCandidateById(id);

        emailService.sendSelectionMail(
                candidate.getEmail(),
                candidate.getName());

        return "Mail Sent Successfully";
    }

    @GetMapping
    public List<Candidate> getAllCandidates() {
        return service.getAllCandidates();
    }

    @GetMapping("/{id}")
    public Candidate getCandidateById(@PathVariable Long id) {
        return service.getCandidateById(id);
    }

    @GetMapping("/filter")
    public List<Candidate> getByScore(
            @RequestParam Integer minScore) {

        return service.getCandidatesByScore(minScore);
    }

    @DeleteMapping("/{id}")
    public String deleteCandidate(@PathVariable Long id) {
        return service.deleteCandidate(id);
    }

    @GetMapping("/stats")
    public DashboardResponse getStats() {
        return service.getDashboardStats();
    }

    @GetMapping("/report/{id}")
    public ResponseEntity<byte[]> getReport(
            @PathVariable Long id) {

        Candidate candidate =
                service.getCandidateById(id);

        byte[] pdf =
                reportService.generateReport(
                        candidate);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=report.pdf")
                .contentType(
                        MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @PutMapping("/status/{id}")
    public Candidate updateStatus(

            @PathVariable Long id,

            @RequestBody StatusRequest request) {

        return candidateService.updateStatus(
                id,
                request.getStatus());
    }

    @PutMapping("/notes/{id}")
    public Candidate updateNotes(

            @PathVariable Long id,

            @RequestBody NotesRequest request) {

        return candidateService.updateNotes(
                id,
                request.getNotes());
    }

    @GetMapping("/ranking")
    public List<RankedCandidate> ranking() {

        return candidateService.getRankingList();
    }

    @GetMapping("/dashboard/charts")
    public DashboardChartsResponse charts() {

        return candidateService.chartData();
    }

    @GetMapping("/history")
    public List<Candidate> screeningHistory() {
        return candidateService.getAllCandidates();
    }

    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {
        return candidateService.getDashboardStats();
    }


}