package com.Feeding.Schoolfedding.domain.entity;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestItem extends BaseEntity {

    @ManyToOne(optional = false)
    @JsonBackReference
    private Request request;

    @ManyToOne(optional = false)
    private FoodItem foodItem;

    @Column(nullable = false)
    private Double quantity;
}
