package com.codewalnut.searchhub.service;

import com.codewalnut.searchhub.dto.ProductResponse;
import com.codewalnut.searchhub.dto.SearchResponse;
import com.codewalnut.searchhub.model.ProductCategory;
import com.codewalnut.searchhub.repository.ProductRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class ProductSearchService {

    private final ProductRepository productRepository;

    public ProductSearchService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public SearchResponse search(
            String query,
            ProductCategory category,
            int page,
            int size
    ) {
        String normalizedQuery = query == null
                ? ""
                : query.trim().toLowerCase(Locale.ROOT);

        Page<ProductResponse> result = productRepository
                .search(normalizedQuery, category, PageRequest.of(page, size))
                .map(ProductResponse::from);

        return new SearchResponse(
                result.getContent(),
                page,
                size,
                result.getTotalElements(),
                result.getTotalPages()
        );
    }
}