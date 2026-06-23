package com.example.audit_service.service.auditsummary;

import com.example.audit_service.dto.AuditLogDTO;
import com.example.audit_service.repository.AuditLogRepository;
import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class AuditSummaryImpl implements AuditSummary{

    private final AuditLogRepository auditLogRepository;

    @Override
    public byte[] getAuditReport(String format, LocalDateTime fromDate, LocalDateTime toDate) {

        var report = auditLogRepository.getAuditReport(fromDate, toDate);

        switch (format.toUpperCase()) {
            case "PDF" -> {
                return generatePdf(report);
            }

            case "EXCEL" -> {
                return generateExcel(report);
            }

            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Wrong format!");
        }
    }

    private byte[] generatePdf(List<AuditLogDTO> report) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            Document document = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document, out);
            document.open();
            document.add(new Paragraph("Audit Report"));
            PdfPTable table = new PdfPTable(7);
            table.setWidthPercentage(100);

            table.addCell("Action");
            table.addCell("Entity Type");
            table.addCell("Entity Id");
            table.addCell("Performed By");
            table.addCell("Role");
            table.addCell("Details");
            table.addCell("Created At");


            for (AuditLogDTO log : report) {

                table.addCell(log.getAction());
                table.addCell(log.getEntityType());
                table.addCell(String.valueOf(log.getEntityId()));
                table.addCell(String.valueOf(log.getPerformedById()));
                table.addCell(String.valueOf(log.getRoleId()));
                table.addCell(log.getDetails());
                table.addCell(String.valueOf(log.getCreatedAt()));
            }

            document.add(table);
            document.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return out.toByteArray();
    }

    private byte[] generateExcel(List<AuditLogDTO> report)  {

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try{
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Audit Report");
            var header = sheet.createRow(0);
            header.createCell(0).setCellValue("Action");
            header.createCell(1).setCellValue("Entity Type");
            header.createCell(2).setCellValue("Entity Id");
            header.createCell(3).setCellValue("Performed By");
            header.createCell(4).setCellValue("Role");
            header.createCell(5).setCellValue("Details");
            header.createCell(6).setCellValue("Created At");

            int rowNum = 1;

            for (AuditLogDTO log : report) {

                Row row = sheet.createRow(rowNum++);

                row.createCell(0).setCellValue(log.getAction());
                row.createCell(1).setCellValue(log.getEntityType());
                row.createCell(2).setCellValue(log.getEntityId());
                row.createCell(3).setCellValue(log.getPerformedById());
                row.createCell(4).setCellValue(log.getRoleId());
                row.createCell(5).setCellValue(log.getDetails());
                row.createCell(6).setCellValue(
                        String.valueOf(log.getCreatedAt()));
            }

            for (int i = 0; i < 7; i++) {
                sheet.autoSizeColumn(i);
            }


            workbook.write(out);
            workbook.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
            return out.toByteArray();

    }
}
