package com.Feeding.Schoolfedding.domain.entity;


import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class School extends BaseEntity {
@Column(nullable = false, unique = true)
private String code;


@Column(nullable = false)
private String schoolName;

@Column(nullable = false)
private String directorName;
@Column(nullable = false)
private String email;
@Column(nullable = false)
private String phoneNumeber;
@Column(nullable = false)
private String schoolAdress;
@Column(nullable = false)
private String schoolstatus;
@Column(nullable = false) 
private String bankaccount;


@ManyToOne(optional = false)
private District district;
}