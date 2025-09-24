package com.Feeding.Schoolfedding.domain.entity;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import com.Feeding.Schoolfedding.domain.enums.DeliveryStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Delivery extends BaseEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryStatus status;

    @OneToMany(mappedBy = "delivery", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<DeliveryItem> items = new ArrayList<>();

    // Helper method
    public void addItem(DeliveryItem item) {
        item.setDelivery(this);
        this.items.add(item);
    }
}
