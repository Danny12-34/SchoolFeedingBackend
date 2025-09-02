package com.Feeding.Schoolfedding.domain.entity;

import java.time.LocalDate;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import com.Feeding.Schoolfedding.domain.enums.ReportStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Report extends BaseEntity {
    @ManyToOne(optional = false)
    private School school;

    private String title;

    @Column(length = 4000)
    private String type;

    @Column(length = 4000)
    private int period;

    @Column(length = 4000)
    private LocalDate generatedDate;

    @ManyToOne(optional = false)
    private User generatedBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReportStatus status;
}
