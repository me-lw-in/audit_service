package com.example.audit_service.controller;

import com.example.audit_service.service.auditsummary.AuditSummary;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;

@RestController
@AllArgsConstructor
@RequestMapping("/api/audit")
class AuditLogController {

    private final AuditSummary auditSummary;

    @GetMapping("/export")
    public ResponseEntity<byte[]> getAuditSummary(
            @RequestParam String format,
            @RequestParam LocalDateTime fromDate,
            @RequestParam LocalDateTime toDate
    ) {
        var file = auditSummary.getAuditReport(format, fromDate, toDate);
        if (format.toUpperCase().equalsIgnoreCase("PDF")) {
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(file);
        } else {
            return ResponseEntity.ok()
                    .contentType(
                            MediaType.parseMediaType(
                                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                            )
                    ).body(file);
        }
    }
}
