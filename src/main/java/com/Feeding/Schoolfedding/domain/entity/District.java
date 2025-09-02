package com.Feeding.Schoolfedding.domain.entity;


import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;


import java.util.ArrayList;
import java.util.List;


@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class District extends BaseEntity {
@Column(nullable = false, unique = true)
private String districtName;

@Column(nullable = false)
private String province;

@Column(nullable = false)
private String status;


@OneToMany(mappedBy = "district", cascade = CascadeType.ALL, orphanRemoval = true)
@Builder.Default
private List<School> schools = new ArrayList<>();
}