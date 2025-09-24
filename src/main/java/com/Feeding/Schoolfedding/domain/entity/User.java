package com.Feeding.Schoolfedding.domain.entity;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import com.Feeding.Schoolfedding.domain.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "users")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class User extends BaseEntity {
    @NotBlank
    @Column(nullable = false, unique = true, name ="Full_name")
    private String username;

    @Email
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    @Column(nullable = false)
    private String password;

    @NotBlank
    @Column(nullable = false)
    private String phone_number;


    @NotBlank
    @Column(nullable = false)
    private String status;


    @NotBlank
    @Column(nullable = false)
    private String last_login;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
}

