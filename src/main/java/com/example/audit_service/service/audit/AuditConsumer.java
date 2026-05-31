package com.example.audit_service.service.audit;

import com.example.audit_service.dto.AuditLogDTO;

public interface AuditConsumer {
    void consume(AuditLogDTO event);
}
