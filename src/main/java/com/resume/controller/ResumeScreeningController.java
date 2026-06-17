package com.resume.controller;

import com.resume.dto.ResumeScreeningRequest;
import com.resume.dto.ScreeningResult;
import com.resume.entity.Candidate;
import com.resume.service.AIService;
import com.resume.service.CandidateService;
import com.resume.service.PDFService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@RequestMapping("/resume")
public class ResumeScreeningController {

    @Autowired
    private PDFService pdfService;

    @Autowired
    private AIService aiService;

    @Autowired
    private CandidateService candidateService;

    @PostMapping(
            value = "/screen",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public Candidate screenResume(
            @RequestPart("file") MultipartFile file,
            @RequestPart("name") String name,
            @RequestPart("email") String email,
            @RequestPart("jobDescription") String jobDescription)
            throws Exception {

        File tempFile =
                File.createTempFile("resume", ".pdf");

        file.transferTo(tempFile);

        String resumeText =
                pdfService.extractText(tempFile);

        ScreeningResult result =
                aiService.analyzeResume(
                        jobDescription,
                        resumeText);

        return candidateService.saveScreenedCandidate(
                name,
                email,
                resumeText,
                jobDescription,
                result.score(),
                result.missingSkills(),
                result.suggestions()
        );
    }
}