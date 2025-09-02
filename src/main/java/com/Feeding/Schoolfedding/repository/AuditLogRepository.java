package com.Feeding.Schoolfedding.repository;
import com.Feeding.Schoolfedding.domain.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {}
