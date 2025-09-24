package com.Feeding.Schoolfedding.domain.entity;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import com.Feeding.Schoolfedding.domain.enums.MealType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DistributionItem extends BaseEntity {

    @ManyToOne(optional = false)
    @JsonBackReference
    private Distribution distribution;

    @ManyToOne(optional = false)
    private FoodItem foodItem;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MealType mealType;

    @Column(nullable = false)
    private Double quantity; // consumed quantity
}
