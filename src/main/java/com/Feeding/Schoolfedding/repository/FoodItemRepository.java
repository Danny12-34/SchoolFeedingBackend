package com.Feeding.Schoolfedding.repository;
import com.Feeding.Schoolfedding.domain.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {}
