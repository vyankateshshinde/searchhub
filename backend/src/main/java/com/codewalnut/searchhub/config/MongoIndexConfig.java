package com.codewalnut.searchhub.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;

import jakarta.annotation.PostConstruct;

@Configuration
public class MongoIndexConfig {

    private final MongoTemplate mongoTemplate;

    public MongoIndexConfig(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @PostConstruct
    public void createIndexes() {

        mongoTemplate.indexOps("products").ensureIndex(
                new Index()
                        .on("active", Sort.Direction.ASC)
                        .on("nameKey", Sort.Direction.ASC)
                        .on("_id", Sort.Direction.ASC)
                        .named("active_nameKey_id_idx")
        );

        mongoTemplate.indexOps("products").ensureIndex(
                new Index()
                        .on("active", Sort.Direction.ASC)
                        .on("category", Sort.Direction.ASC)
                        .on("nameKey", Sort.Direction.ASC)
                        .on("_id", Sort.Direction.ASC)
                        .named("active_category_nameKey_id_idx")
        );
    }
}