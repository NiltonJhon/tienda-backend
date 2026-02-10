package com.tutienda.tiendabackend.product.service;

import com.tutienda.tiendabackend.product.dto.ProductResponse;
import com.tutienda.tiendabackend.product.dto.ProductVariantResponse;
import com.tutienda.tiendabackend.product.dto.VariantStockResponse;
import com.tutienda.tiendabackend.product.entity.Product;
import com.tutienda.tiendabackend.product.entity.ProductVariant;
import com.tutienda.tiendabackend.product.entity.VariantStock;
import com.tutienda.tiendabackend.product.repository.ProductRepository;
import com.tutienda.tiendabackend.product.repository.ProductVariantRepository;
import com.tutienda.tiendabackend.product.repository.VariantStockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.tutienda.tiendabackend.product.dto.ProductCreateRequest;


import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductVariantRepository productVariantRepository;
    private final VariantStockRepository variantStockRepository;

    // 📦 Productos visibles
    public List<ProductResponse> getActiveProducts() {
        return productRepository.findAll()
                .stream()
                .filter(Product::getActive)
                .map(product -> ProductResponse.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .description(product.getDescription())
                        .build()
                )
                .toList();
    }

    // 👕 Tallas por producto
    public List<ProductVariantResponse> getVariantsByProduct(Long productId) {
        return productVariantRepository.findByProductIdAndActiveTrue(productId)
                .stream()
                .map(variant -> ProductVariantResponse.builder()
                        .id(variant.getId())
                        .size(variant.getSize())
                        .build()
                )
                .toList();
    }

    // 🎨 Packs + colores + stock
    public List<VariantStockResponse> getStockByVariant(Long variantId) {
        return variantStockRepository.findByProductVariantId(variantId)
                .stream()
                .map(stock -> VariantStockResponse.builder()
                        .id(stock.getId())
                        .color(stock.getColor())
                        .packSize(stock.getPackSize())
                        .price(stock.getPrice())
                        .stock(stock.getStock())
                        .build()
                )
                .toList();
    }
    public ProductResponse createProduct(ProductCreateRequest request) {

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .active(true)
                .build();

        Product saved = productRepository.save(product);

        return ProductResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .description(saved.getDescription())
                .build();
    }
}
