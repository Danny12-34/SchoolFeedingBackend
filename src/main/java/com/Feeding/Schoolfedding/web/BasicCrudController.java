package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.base.BaseEntity;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public abstract class BasicCrudController<T extends BaseEntity> {
    protected final JpaRepository<T, Long> repository;

    protected BasicCrudController(JpaRepository<T, Long> repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<T> findAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<T> findOne(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public T create(@Valid @RequestBody T entity) { return repository.save(entity); }

    @PutMapping("/{id}")
    public ResponseEntity<T> update(@PathVariable Long id, @Valid @RequestBody T entity) {
        return repository.findById(id).map(e -> {
            entity.setId(id);
            return ResponseEntity.ok(repository.save(entity));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        return repository.findById(id).map(e -> { repository.delete(e); return ResponseEntity.noContent().build(); })
                .orElse(ResponseEntity.notFound().build());
    }
}
