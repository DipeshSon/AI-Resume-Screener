package com.resume.service;


import com.resume.dto.CandidateRequest;
import com.resume.entity.Candidate;
import com.resume.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.resume.dto.DashboardResponse;
import com.resume.dto.RankedCandidate;
import com.resume.dto.DashboardChartsResponse;
import com.resume.service.AIService;

@Service
public class CandidateService {

    @Autowired
    private AIService aiService;

    @Autowired
    private CandidateRepository repository;

    public Candidate saveCandidate(
            CandidateRequest request) {

        Candidate candidate = new Candidate();

        candidate.setName(request.getName());
        candidate.setResumeText(
                request.getResumeText());

        return repository.save(candidate);
    }

    public List<Candidate> getAllCandidates() {
        return repository.findAll();
    }

    public Candidate getCandidateById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate Not Found"));
    }

    public List<Candidate> getCandidatesByScore(Integer score) {
        return repository.findByScoreGreaterThanEqual(score);
    }

    public String deleteCandidate(Long id) {
        repository.deleteById(id);
        return "Candidate Deleted Successfully";
    }

    public List<Candidate> getRanking() {
        return repository.findAllByOrderByScoreDesc();
    }


    public Candidate updateScreeningResult(
            Long id,
            Integer score,
            String missingSkills,
            String suggestions) {

        Candidate candidate =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Candidate Not Found"));

        candidate.setScore(score);
        candidate.setMissingSkills(missingSkills);
        candidate.setSuggestions(suggestions);

        return repository.save(candidate);
    }

    public DashboardResponse getDashboardStats() {

        List<Candidate> candidates =
                repository.findAll();

        long totalCandidates =
                candidates.size();

        double averageScore =
                candidates.stream()
                        .mapToInt(Candidate::getScore)
                        .average()
                        .orElse(0);

        long selectedCandidates =
                repository.countByScoreGreaterThanEqual(70);

        return new DashboardResponse(
                totalCandidates,
                averageScore,
                selectedCandidates
        );
    }
    public Candidate updateStatus(
            Long id,
            String status) {

        Candidate candidate =
                repository.findById(id)
                        .orElseThrow();

        candidate.setStatus(status);

        return repository.save(candidate);
    }

    public Candidate updateNotes(
            Long id,
            String notes) {

        Candidate candidate =
                repository.findById(id)
                        .orElseThrow();

        candidate.setRecruiterNotes(notes);

        return repository.save(candidate);
    }

    public Candidate saveScreenedCandidate(
            String name,
            String email,
            String resumeText,
            String jobDescription,
            Integer score,
            String missingSkills,

            String suggestions) {

        Candidate candidate = new Candidate();

        candidate.setName(name);
        candidate.setEmail(email);
        candidate.setResumeText(resumeText);
        candidate.setJobDescription(jobDescription);

        candidate.setScore(score);
        candidate.setMissingSkills(missingSkills);
        candidate.setSuggestions(suggestions);

        String summary =
                aiService.generateSummary(
                        resumeText);

        candidate.setAiSummary(summary);

        candidate.setStatus("PENDING");

        return repository.save(candidate);
    }

    public List<RankedCandidate> getRankingList() {

        return repository
                .findAllByOrderByScoreDesc()
                .stream()
                .map(candidate ->
                        new RankedCandidate(
                                candidate.getId(),
                                candidate.getName(),
                                candidate.getScore()))
                .toList();
    }

    public DashboardChartsResponse chartData() {

        long selected =
                repository.countByStatus(
                        "SELECTED");

        long rejected =
                repository.countByStatus(
                        "REJECTED");

        long pending =
                repository.countByStatus(
                        "PENDING");

        return new DashboardChartsResponse(
                selected,
                rejected,
                pending
        );
    }


}