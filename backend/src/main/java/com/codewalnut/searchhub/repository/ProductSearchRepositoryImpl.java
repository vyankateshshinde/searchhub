
package com.codewalnut.searchhub.repository;

import com.codewalnut.searchhub.model.Product;
import com.codewalnut.searchhub.model.ProductCategory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.regex.Pattern;

@Repository
public class ProductSearchRepositoryImpl implements ProductSearchRepository {

    private final MongoTemplate mongoTemplate;

    public ProductSearchRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public Page<Product> search(
            String query,
            ProductCategory category,
            Pageable pageable
    ) {
        Criteria criteria = Criteria.where("active").is(true);

        if (query != null && !query.isBlank()) {
            String partialMatch = ".*" + Pattern.quote(query) + ".*";

            criteria.and("nameKey").regex(partialMatch);
        }

        if (category != null) {
            criteria.and("category").is(category);
        }

        Query searchQuery = new Query(criteria);

        searchQuery.with(Sort.by(
                Sort.Order.asc("nameKey"),
                Sort.Order.asc("_id")
        ));

        searchQuery.with(pageable);

        Query countQuery = new Query(criteria);

        var products = mongoTemplate.find(searchQuery, Product.class);
        long total = mongoTemplate.count(countQuery, Product.class);

        return new PageImpl<>(products, pageable, total);
    }
}
