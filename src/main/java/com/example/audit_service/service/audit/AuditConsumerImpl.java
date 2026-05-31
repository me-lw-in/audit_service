package com.example.audit_service.service.audit;

import com.example.audit_service.dto.AuditLogDTO;
import com.example.audit_service.entity.AuditLog;
import com.example.audit_service.repository.AuditLogRepository;
import lombok.AllArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@AllArgsConstructor
public class AuditConsumerImpl implements AuditConsumer {

    private final AuditLogRepository auditLogRepository;

    @Override
    @KafkaListener(topics = "audit-events", groupId = "audit-group")
    public void consume(AuditLogDTO event) {
        var audit = new AuditLog();
        audit.setAction(event.getAction());
        audit.setEntityType(event.getEntityType());
        audit.setEntityId(event.getEntityId());
        audit.setPerformedBy(event.getPerformedById());
        audit.setRoleId(event.getRoleId());
        audit.setDetails(StringUtils.hasText(event.getDetails()) ? event.getDetails() : null);
        audit.setCreatedAt(event.getCreatedAt());
        auditLogRepository.save(audit);
    }
}
