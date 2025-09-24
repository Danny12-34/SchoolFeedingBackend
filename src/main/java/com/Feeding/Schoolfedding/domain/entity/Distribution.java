package com.Feeding.Schoolfedding.domain.entity;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Distribution extends BaseEntity {

    @ManyToOne(optional = false)
    private School school;

    private LocalDate distribution_date;

    @OneToMany(mappedBy = "distribution", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @JsonManagedReference
    private List<DistributionItem> items = new ArrayList<>();

    // Helper method to link child items
    public void addItem(DistributionItem item) {
        items.add(item);
        item.setDistribution(this);
    }
}
