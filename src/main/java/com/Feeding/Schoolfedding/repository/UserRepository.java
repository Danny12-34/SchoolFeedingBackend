package com.Feeding.Schoolfedding.repository;

import com.Feeding.Schoolfedding.domain.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {}
