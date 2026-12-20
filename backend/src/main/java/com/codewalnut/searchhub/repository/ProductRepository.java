package com.codewalnut.searchhub.repository;

import com.codewalnut.searchhub.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends
        MongoRepository<Product, String>,
        ProductSearchRepository {
}