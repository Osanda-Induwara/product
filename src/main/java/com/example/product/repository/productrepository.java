package com.example.product.repository;
import com.example.product.entity.product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface productrepository extends JpaRepository<product, Long> {
    List<product> findByCategoryIgnoreCase(String category);
    Optional<product> findByNameIgnoreCase(String name);
    void deleteByNameIgnoreCase(String name);
}
