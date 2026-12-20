package com.codewalnut.searchhub.dto;

import com.codewalnut.searchhub.model.Product;
import com.codewalnut.searchhub.model.ProductCategory;

public record ProductResponse(
        String id,
        String name,
        ProductCategory category,
        int priceCents
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPriceCents()
        );
    }
}