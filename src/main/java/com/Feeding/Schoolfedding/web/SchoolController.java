package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.School;
import com.Feeding.Schoolfedding.repository.SchoolRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/schools")
public class SchoolController extends BasicCrudController<School> {
    public SchoolController(SchoolRepository repo) { super(repo); }
}
