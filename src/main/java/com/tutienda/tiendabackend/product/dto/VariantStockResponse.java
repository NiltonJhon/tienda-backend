package com.tutienda.tiendabackend.product.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VariantStockResponse {

    private Long id;
    private String color;
    private Integer packSize;
    private Double price;
    private Integer stock;
}
