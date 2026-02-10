package com.tutienda.tiendabackend.product.controller;

import com.tutienda.tiendabackend.product.dto.ProductResponse;
import com.tutienda.tiendabackend.product.dto.ProductVariantResponse;
import com.tutienda.tiendabackend.product.dto.VariantStockResponse;
import com.tutienda.tiendabackend.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProducts() {
        return ResponseEntity.ok(productService.getActiveProducts());
    }

    @GetMapping("/{productId}/variants")
    public ResponseEntity<List<ProductVariantResponse>> getVariants(
            @PathVariable Long productId
    ) {
        return ResponseEntity.ok(productService.getVariantsByProduct(productId));
    }

    @GetMapping("/variants/{variantId}/stock")
    public ResponseEntity<List<VariantStockResponse>> getVariantStock(
            @PathVariable Long variantId
    ) {
        return ResponseEntity.ok(productService.getStockByVariant(variantId));
    }
}
