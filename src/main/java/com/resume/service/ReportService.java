package com.resume.service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.resume.entity.Candidate;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class ReportService {

    public byte[] generateReport(
            Candidate candidate) {

        try {

            Document document =
                    new Document();

            ByteArrayOutputStream output =
                    new ByteArrayOutputStream();

            PdfWriter.getInstance(
                    document,
                    output);

            document.open();

            document.add(
                    new Paragraph(
                            "AI Resume Screening Report"));

            document.add(new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Name: "
                                    + candidate.getName()));

            document.add(
                    new Paragraph(
                            "Email: "
                                    + candidate.getEmail()));

            document.add(
                    new Paragraph(
                            "Score: "
                                    + candidate.getScore()
                                    + "%"));

            document.add(new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Missing Skills: "
                                    + candidate.getMissingSkills()));

            document.add(new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Suggestions: "
                                    + candidate.getSuggestions()));

            document.close();

            return output.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}