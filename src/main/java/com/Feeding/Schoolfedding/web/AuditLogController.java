package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.AuditLog;
import com.Feeding.Schoolfedding.repository.AuditLogRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit-logs")
public class AuditLogController extends BasicCrudController<AuditLog> {
    public AuditLogController(AuditLogRepository repo) { super(repo); }
}
