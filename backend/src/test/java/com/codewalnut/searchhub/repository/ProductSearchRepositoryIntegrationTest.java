
package com.codewalnut.searchhub.repository;

import com.codewalnut.searchhub.model.Product;
import com.codewalnut.searchhub.model.ProductCategory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.MongoTemplate;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest(properties = {
        "spring.mongodb.uri=mongodb://localhost:27017/searchhub_test"
})
@Import(ProductSearchRepositoryImpl.class)
class ProductSearchRepositoryIntegrationTest {

    @Autowired
    private ProductRepository repository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @BeforeEach
    void setUp() {
        mongoTemplate.dropCollection("products");

        repository.save(new Product(
                "Alpha Drill", "alpha drill",
                ProductCategory.TOOLS, 10000, true
        ));

        repository.save(new Product(
                "Alpha Driver", "alpha driver",
                ProductCategory.TOOLS, 15000, true
        ));

        repository.save(new Product(
                "Alpha Notebook", "alpha notebook",
                ProductCategory.OFFICE, 1200, true
        ));

        repository.save(new Product(
                "Alpha Hidden", "alpha hidden",
                ProductCategory.TOOLS, 3000, false
        ));

        repository.save(new Product(
                "Beta Drill", "beta drill",
                ProductCategory.TOOLS, 8000, true
        ));
    }

    @Test
    void shouldSearchByNamePrefix() {
        Page<Product> result = repository.search(
                "alpha", null, PageRequest.of(0, 10)
        );

        assertEquals(3, result.getTotalElements());
    }

    @Test
    void shouldNotMatchProductNameSuffix() {
        Page<Product> result = repository.search(
                "drill", null, PageRequest.of(0, 10)
        );

        assertEquals(0, result.getTotalElements());
    }

    @Test
    void shouldFilterByCategory() {
        Page<Product> result = repository.search(
                "alpha",
                ProductCategory.TOOLS,
                PageRequest.of(0, 10)
        );

        assertEquals(2, result.getTotalElements());

        assertEquals(
                "Alpha Drill",
                result.getContent().get(0).getName()
        );

        assertEquals(
                "Alpha Driver",
                result.getContent().get(1).getName()
        );
    }

    @Test
    void shouldExcludeInactiveProducts() {
        Page<Product> result = repository.search(
                "alpha", null, PageRequest.of(0, 10)
        );

        assertEquals(3, result.getTotalElements());
    }

    @Test
    void shouldReturnCorrectPagination() {
        Page<Product> result = repository.search(
                "",
                null,
                PageRequest.of(0, 2)
        );

        assertEquals(4, result.getTotalElements());
        assertEquals(2, result.getContent().size());
        assertEquals(2, result.getTotalPages());
    }
}
