package com.Feeding.Schoolfedding.repository;
import com.Feeding.Schoolfedding.domain.entity.Request;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RequestRepository extends JpaRepository<Request, Long> {}