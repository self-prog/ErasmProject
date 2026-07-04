package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.AuditLogDTO;
import com.erasmProject.entity.AuditLog;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.AuditLogMapper;
import com.erasmProject.repository.AuditLogRepository;
import com.erasmProject.service.AuditLogService;

@Service
public class AuditLogServiceImpl implements AuditLogService {
	private static final Logger logger =
	        LoggerFactory.getLogger(AuditLogServiceImpl.class);

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private AuditLogMapper auditLogMapper;

    @Override
    public AuditLogDTO saveAuditLog(AuditLogDTO auditLogDTO) {
     	logger.info("Creating audit log.");

        AuditLog auditLog = auditLogMapper.toEntity(auditLogDTO);
        AuditLog savedAuditLog = auditLogRepository.save(auditLog);
        logger.info("Audit log created successfully.");

        return auditLogMapper.toDTO(savedAuditLog);
    }

    @Override
    public AuditLogDTO updateAuditLog(Integer auditId, AuditLogDTO auditLogDTO) {
    	    logger.info("Updating audit log with ID: {}", auditId);

        AuditLog auditLog = auditLogRepository.findById(auditId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Audit Log not found with id : " + auditId));

        auditLog.setAction(auditLogDTO.getAction());
        auditLog.setCreatedDate(auditLogDTO.getCreatedDate());
        auditLog.setModifiedDate(auditLogDTO.getModifiedDate());

        AuditLog updatedAuditLog = auditLogRepository.save(auditLog);
        logger.info("Audit log updated successfully.");

        return auditLogMapper.toDTO(updatedAuditLog);
    }

    @Override
    public void deleteAuditLog(Integer auditId) {
    	    logger.info("Deleting audit log with ID: {}", auditId);

        auditLogRepository.deleteById(auditId);
        logger.info("Audit log deleted successfully.");

    }

    @Override
    public AuditLogDTO getAuditLogById(Integer auditId) {
     	logger.info("Fetching audit log with ID: {}", auditId);

        AuditLog auditLog = auditLogRepository.findById(auditId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Audit Log not found with id : " + auditId));

        return auditLogMapper.toDTO(auditLog);
    }

    @Override
    public List<AuditLogDTO> getAllAuditLogs() {
    	    logger.info("Fetching all audit logs.");

        List<AuditLog> auditLogList = auditLogRepository.findAll();

        List<AuditLogDTO> auditLogDTOList = auditLogList.stream()
                .map(auditLog -> auditLogMapper.toDTO(auditLog))
                .collect(Collectors.toList());

        return auditLogDTOList;
    }

}