package com.example.audit_service.repository;

import com.example.audit_service.dto.AuditLogDTO;
import com.example.audit_service.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    @Query("""
    SELECT new com.example.audit_service.dto.AuditLogDTO(
        a.action,
        a.entityType,
        a.entityId,
        a.performedBy,
        a.roleId,
        a.details,
        a.createdAt
    )
    FROM AuditLog a
    WHERE a.createdAt BETWEEN :fromDate AND :toDate
    """)
    List<AuditLogDTO> getAuditReport(@Param("fromDate") LocalDateTime fromDate,  @Param("toDate") LocalDateTime toDate);
}
