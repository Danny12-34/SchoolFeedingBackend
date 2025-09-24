package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.FoodItem;
import com.Feeding.Schoolfedding.repository.FoodItemRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/food-items")
public class FoodItemController extends BasicCrudController<FoodItem> {
    public FoodItemController(FoodItemRepository repo) { super(repo); }
}
