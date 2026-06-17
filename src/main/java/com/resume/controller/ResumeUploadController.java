package com.resume.controller;

import com.resume.service.PDFService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@RequestMapping("/resume")
public class ResumeUploadController {

    @Autowired
    private PDFService pdfService;

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public String uploadResume(
            @RequestPart("file") MultipartFile file)
            throws Exception {

        File tempFile =
                File.createTempFile("resume", ".pdf");

        file.transferTo(tempFile);

        return pdfService.extractText(tempFile);
    }
}