package com.Feeding.Schoolfedding.domain.entity;


import java.time.LocalDate;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import com.Feeding.Schoolfedding.domain.enums.InventoryStatus;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"school_id", "food_item_id"}))
public class Inventory extends BaseEntity {
@ManyToOne(optional = false)
private School school;


@ManyToOne(optional = false)
private FoodItem foodItem;


@Column(nullable = false)
private Double quantity; // in item unit

@Column(nullable = false)
private LocalDate expiredDate;

@Column(nullable = false)
private Double location;


@Enumerated(EnumType.STRING)
@Column(nullable = false)
private InventoryStatus status;
}