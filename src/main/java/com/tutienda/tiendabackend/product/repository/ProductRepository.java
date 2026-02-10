package com.tutienda.tiendabackend.product.repository;

import com.tutienda.tiendabackend.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
