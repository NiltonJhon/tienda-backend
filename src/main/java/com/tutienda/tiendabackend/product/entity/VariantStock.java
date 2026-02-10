package com.tutienda.tiendabackend.product.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "variant_stocks",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "product_variant_id",
                                "color",
                                "pack_size"
                        }
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VariantStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación: muchos stocks pertenecen a una variant
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_variant_id", nullable = false)
    private ProductVariant productVariant;

    @Column(nullable = false, length = 50)
    private String color;

    // 3, 6, 12
    @Column(name = "pack_size", nullable = false)
    private Integer packSize;

    // Precio FINAL para este pack
    @Column(nullable = false)
    private Double price;

    // Cantidad de packs disponibles
    @Column(nullable = false)
    private Integer stock;
}
