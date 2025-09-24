package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.Inventory;
import com.Feeding.Schoolfedding.repository.InventoryRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventories")
public class InventoryController extends BasicCrudController<Inventory> {
    public InventoryController(InventoryRepository repo) { super(repo); }
}
