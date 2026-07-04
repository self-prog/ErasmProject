package com.erasmProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erasmProject.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Integer> {

}