package com.Feeding.Schoolfedding.domain.entity;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItem extends BaseEntity {
    @ManyToOne(optional = false)
    private Order order;

    @ManyToOne(optional = false)
    private FoodItem foodItem;

    @Column(nullable = false)
    private Double quantity;
}
