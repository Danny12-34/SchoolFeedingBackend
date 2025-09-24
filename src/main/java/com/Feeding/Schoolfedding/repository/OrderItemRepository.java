package com.Feeding.Schoolfedding.repository;
import com.Feeding.Schoolfedding.domain.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {}
