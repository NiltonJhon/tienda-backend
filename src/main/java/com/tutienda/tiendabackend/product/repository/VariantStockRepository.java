package com.tutienda.tiendabackend.product.repository;

import com.tutienda.tiendabackend.product.entity.VariantStock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VariantStockRepository extends JpaRepository<VariantStock, Long> {

    List<VariantStock> findByProductVariantId(Long productVariantId);
}