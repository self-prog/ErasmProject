package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.AuditLogDTO;

public interface AuditLogService {

    AuditLogDTO saveAuditLog(AuditLogDTO auditLogDTO);

    AuditLogDTO updateAuditLog(Integer auditId, AuditLogDTO auditLogDTO);

    void deleteAuditLog(Integer auditId);

    AuditLogDTO getAuditLogById(Integer auditId);

    List<AuditLogDTO> getAllAuditLogs();

}
