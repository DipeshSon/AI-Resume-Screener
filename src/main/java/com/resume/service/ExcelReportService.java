package com.resume.service;

import com.resume.entity.Candidate;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ExcelReportService {

    public byte[] generateExcelReport(
            List<Candidate> candidates)
            throws Exception {

        Workbook workbook =
                new XSSFWorkbook();

        Sheet sheet =
                workbook.createSheet("Candidates");

        Row header =
                sheet.createRow(0);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Name");
        header.createCell(2).setCellValue("Email");
        header.createCell(3).setCellValue("Score");
        header.createCell(4).setCellValue("Status");
        header.createCell(5).setCellValue("Missing Skills");

        int rowNum = 1;

        for (Candidate candidate : candidates) {

            Row row =
                    sheet.createRow(rowNum++);

            row.createCell(0)
                    .setCellValue(candidate.getId());

            row.createCell(1)
                    .setCellValue(candidate.getName());

            row.createCell(2)
                    .setCellValue(candidate.getEmail());

            row.createCell(3)
                    .setCellValue(candidate.getScore());

            row.createCell(4)
                    .setCellValue(candidate.getStatus());

            row.createCell(5)
                    .setCellValue(
                            candidate.getMissingSkills());
        }

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        workbook.write(output);
        workbook.close();

        return output.toByteArray();
    }
}