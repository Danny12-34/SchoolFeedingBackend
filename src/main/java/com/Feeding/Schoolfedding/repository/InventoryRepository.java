package com.Feeding.Schoolfedding.repository;
import com.Feeding.Schoolfedding.domain.entity.Inventory;
import com.Feeding.Schoolfedding.domain.entity.School;
import com.Feeding.Schoolfedding.domain.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    Optional<Inventory> findBySchoolAndFoodItem(School school, FoodItem foodItem);
}
