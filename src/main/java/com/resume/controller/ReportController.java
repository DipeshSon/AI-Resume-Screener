package com.resume.controller;

import com.resume.entity.Candidate;
import com.resume.service.CandidateService;
import com.resume.service.ExcelReportService;
import com.resume.service.PDFReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private PDFReportService pdfReportService;

    @Autowired
    private ExcelReportService excelReportService;

    @GetMapping("/pdf/{candidateId}")
    public ResponseEntity<byte[]> generatePdf(
            @PathVariable Long candidateId)
            throws Exception {

        Candidate candidate =
                candidateService.getCandidateById(candidateId);

        byte[] pdf =
                pdfReportService.generateCandidateReport(candidate);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @GetMapping("/excel")
    public ResponseEntity<byte[]> generateExcel()
            throws Exception {

        byte[] excel =
                excelReportService.generateExcelReport(
                        candidateService.getAllCandidates());

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=candidates.xlsx")
                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM)
                .body(excel);
    }
}