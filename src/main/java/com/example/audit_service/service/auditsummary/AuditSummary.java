package com.example.audit_service.service.auditsummary;

import java.time.LocalDateTime;

public interface AuditSummary {

    byte[] getAuditReport(String format, LocalDateTime fromDate, LocalDateTime toDate);
}
