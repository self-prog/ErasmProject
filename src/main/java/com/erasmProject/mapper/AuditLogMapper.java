package com.erasmProject.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.erasmProject.dto.AuditLogDTO;
import com.erasmProject.entity.AuditLog;

@Component
public class AuditLogMapper {

    @Autowired
    private UserMapper userMapper;

    public AuditLogDTO toDTO(AuditLog audit) {

        if (audit == null)
            return null;

        AuditLogDTO dto = new AuditLogDTO();

        dto.setAuditId(audit.getAuditId());
        dto.setAction(audit.getAction());
        dto.setCreatedBy(userMapper.toDTO(audit.getCreatedBy()).getEmail());
        dto.setModifiedBy(userMapper.toDTO(audit.getModifiedBy()).getEmail());
        dto.setCreatedDate(audit.getCreatedDate());
        dto.setModifiedDate(audit.getModifiedDate());

        return dto;
    }

    public AuditLog toEntity(AuditLogDTO dto) {

        if (dto == null)
            return null;

        AuditLog audit = new AuditLog();

        audit.setAuditId(dto.getAuditId());
        audit.setAction(dto.getAction());
        audit.setCreatedDate(dto.getCreatedDate());
        audit.setModifiedDate(dto.getModifiedDate());

        return audit;
    }
}