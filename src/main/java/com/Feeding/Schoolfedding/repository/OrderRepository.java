package com.Feeding.Schoolfedding.repository;
import com.Feeding.Schoolfedding.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<Order, Long> {}
