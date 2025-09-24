package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.Supplier;
import com.Feeding.Schoolfedding.repository.SupplierRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController extends BasicCrudController<Supplier> {
    public SupplierController(SupplierRepository repo) { super(repo); }
}
