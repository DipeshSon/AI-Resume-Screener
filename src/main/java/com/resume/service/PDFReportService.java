package com.resume.service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import com.resume.entity.Candidate;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PDFReportService {

    public byte[] generateCandidateReport(
            Candidate candidate)
            throws Exception {

        ByteArrayOutputStream outputStream =
                new ByteArrayOutputStream();

        Document document =
                new Document();

        PdfWriter.getInstance(
                document,
                outputStream);

        document.open();

        document.add(
                new Paragraph(
                        "Resume Screening Report"));

        document.add(
                new Paragraph(" "));

        document.add(
                new Paragraph(
                        "Name : " +
                                candidate.getName()));

        document.add(
                new Paragraph(
                        "Email : " +
                                candidate.getEmail()));

        document.add(
                new Paragraph(
                        "Score : " +
                                candidate.getScore()));

        document.add(
                new Paragraph(
                        "Status : " +
                                candidate.getStatus()));

        document.add(
                new Paragraph(
                        "Missing Skills : " +
                                candidate.getMissingSkills()));

        document.add(
                new Paragraph(
                        "Suggestions : " +
                                candidate.getSuggestions()));

        document.add(
                new Paragraph(
                        "Recruiter Notes : " +
                                candidate.getRecruiterNotes()));

        document.close();

        return outputStream.toByteArray();
    }
}