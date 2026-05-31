package com.example.audit_service.dto;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuditLogDTO {
    private String action;
    private String entityType;
    private Long entityId;
    private Long performedById;
    private Byte roleId;
    private String details;
    private LocalDateTime createdAt;
}
