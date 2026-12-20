package com.codewalnut.searchhub.repository;

import com.codewalnut.searchhub.model.Product;
import com.codewalnut.searchhub.model.ProductCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductSearchRepository {

    Page<Product> search(
            String query,
            ProductCategory category,
            Pageable pageable
    );
}