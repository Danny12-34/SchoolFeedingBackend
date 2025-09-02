package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.Report;
import com.Feeding.Schoolfedding.repository.ReportRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController extends BasicCrudController<Report> {
    public ReportController(ReportRepository repo) { super(repo); }
}
