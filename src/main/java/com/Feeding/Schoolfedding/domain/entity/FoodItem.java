package com.Feeding.Schoolfedding.domain.entity;


import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class FoodItem extends BaseEntity {
@Column(nullable = false, unique = true)
private String foodName;

@Column(nullable = false)
private String foodCategory;

@Column(nullable = false)
private String unit; // e.g., KG, LITRE, PACK

@Column(nullable = false)
private String status;

@Column(nullable = false)
private String quantity;

@Column(nullable = false)
private int price_per_unit;
}