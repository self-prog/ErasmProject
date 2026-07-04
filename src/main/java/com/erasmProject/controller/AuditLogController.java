package com.erasmProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erasmProject.dto.AuditLogDTO;
import com.erasmProject.service.AuditLogService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auditlogs")
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;

    @PostMapping("/add")
    public AuditLogDTO addAuditLog(@Valid @RequestBody AuditLogDTO auditLogDTO) {

        return auditLogService.saveAuditLog(auditLogDTO);
    }

    @GetMapping("/details/{id}")
    public AuditLogDTO getAuditLog(@PathVariable("id") Integer id) {

        return auditLogService.getAuditLogById(id);
    }

    @GetMapping("/all")
    public List<AuditLogDTO> getAllAuditLogs() {

        return auditLogService.getAllAuditLogs();
    }

    @PutMapping("/update/{id}")
    public AuditLogDTO updateAuditLog(@Valid @RequestBody AuditLogDTO auditLogDTO,
            @PathVariable("id") Integer id) {

        return auditLogService.updateAuditLog(id, auditLogDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAuditLog(@PathVariable("id") Integer id) {

        auditLogService.deleteAuditLog(id);
    }

}