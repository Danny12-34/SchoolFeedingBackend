package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.District;
import com.Feeding.Schoolfedding.repository.DistrictRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/districts")
public class DistrictController extends BasicCrudController<District> {
    public DistrictController(DistrictRepository repo) { super(repo); }
}
