package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasmProject.dto.AuditLogDTO;
import com.erasmProject.entity.AuditLog;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.AuditLogMapper;
import com.erasmProject.repository.AuditLogRepository;

@ExtendWith(MockitoExtension.class)
public class AuditLogServiceImplTest {

    @Mock
    private AuditLogRepository auditLogRepository;

    @Mock
    private AuditLogMapper auditLogMapper;

    @InjectMocks
    private AuditLogServiceImpl auditLogService;

    @Test
    void testSaveAuditLog() {

        AuditLogDTO dto = new AuditLogDTO();
        dto.setAuditId(1);
        dto.setAction("CREATE");
        dto.setCreatedDate(LocalDateTime.now());
        dto.setModifiedDate(LocalDateTime.now());

        AuditLog auditLog = new AuditLog();
        auditLog.setAuditId(1);

        when(auditLogMapper.toEntity(dto)).thenReturn(auditLog);
        when(auditLogRepository.save(auditLog)).thenReturn(auditLog);
        when(auditLogMapper.toDTO(auditLog)).thenReturn(dto);

        AuditLogDTO result = auditLogService.saveAuditLog(dto);

        assertEquals(1, result.getAuditId());
        assertEquals("CREATE", result.getAction());

        verify(auditLogRepository).save(auditLog);
    }

    @Test
    void testGetAuditLogById() {

        AuditLog auditLog = new AuditLog();
        auditLog.setAuditId(1);

        AuditLogDTO dto = new AuditLogDTO();
        dto.setAuditId(1);

        when(auditLogRepository.findById(1))
                .thenReturn(Optional.of(auditLog));

        when(auditLogMapper.toDTO(auditLog))
                .thenReturn(dto);

        AuditLogDTO result = auditLogService.getAuditLogById(1);

        assertEquals(1, result.getAuditId());
    }

    @Test
    void testGetAuditLogById_NotFound() {

        when(auditLogRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> auditLogService.getAuditLogById(1));
    }

    @Test
    void testUpdateAuditLog() {

        AuditLog existing = new AuditLog();
        existing.setAuditId(1);

        AuditLogDTO dto = new AuditLogDTO();
        dto.setAction("UPDATE");
        dto.setCreatedDate(LocalDateTime.now());
        dto.setModifiedDate(LocalDateTime.now());

        AuditLog updated = new AuditLog();
        updated.setAuditId(1);
        updated.setAction("UPDATE");

        AuditLogDTO updatedDTO = new AuditLogDTO();
        updatedDTO.setAuditId(1);
        updatedDTO.setAction("UPDATE");

        when(auditLogRepository.findById(1))
                .thenReturn(Optional.of(existing));

        when(auditLogRepository.save(existing))
                .thenReturn(updated);

        when(auditLogMapper.toDTO(updated))
                .thenReturn(updatedDTO);

        AuditLogDTO result = auditLogService.updateAuditLog(1, dto);

        assertEquals("UPDATE", result.getAction());

        verify(auditLogRepository).save(existing);
    }

    @Test
    void testUpdateAuditLog_NotFound() {

        AuditLogDTO dto = new AuditLogDTO();

        when(auditLogRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> auditLogService.updateAuditLog(1, dto));
    }

    @Test
    void testDeleteAuditLog() {

        auditLogService.deleteAuditLog(1);

        verify(auditLogRepository).deleteById(1);
    }

    @Test
    void testGetAllAuditLogs() {

        AuditLog a1 = new AuditLog();
        a1.setAuditId(1);

        AuditLog a2 = new AuditLog();
        a2.setAuditId(2);

        AuditLogDTO d1 = new AuditLogDTO();
        d1.setAuditId(1);

        AuditLogDTO d2 = new AuditLogDTO();
        d2.setAuditId(2);

        when(auditLogRepository.findAll())
                .thenReturn(Arrays.asList(a1, a2));

        when(auditLogMapper.toDTO(a1)).thenReturn(d1);
        when(auditLogMapper.toDTO(a2)).thenReturn(d2);

        List<AuditLogDTO> result = auditLogService.getAllAuditLogs();

        assertEquals(2, result.size());
        assertEquals(1, result.get(0).getAuditId());
        assertEquals(2, result.get(1).getAuditId());

        verify(auditLogRepository).findAll();
    }
}