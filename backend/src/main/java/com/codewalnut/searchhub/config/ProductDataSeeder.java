
package com.codewalnut.searchhub.config;

import com.codewalnut.searchhub.model.Product;
import com.codewalnut.searchhub.model.ProductCategory;
import com.codewalnut.searchhub.repository.ProductRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Configuration
public class ProductDataSeeder {

    @Bean
    CommandLineRunner seedProducts(
            ProductRepository repository,
            MongoTemplate mongoTemplate
    ) {
        return args -> {

            System.out.println(">>> CONNECTED DATABASE: "
                    + mongoTemplate.getDb().getName());

            System.out.println(">>> PRODUCT SEEDER STARTED <<<");

            long existingCount = repository.count();

            System.out.println("Existing products: " + existingCount);

            if (existingCount > 0) {
                System.out.println("Seeding skipped: products already exist.");
                return;
            }

            List<Product> products = new ArrayList<>();

            addProduct(products, "FIX-001", "Alpha Drill",
                    ProductCategory.TOOLS, 10000, true);

            addProduct(products, "FIX-002", "Alpha Drill",
                    ProductCategory.TOOLS, 12000, true);

            addProduct(products, "FIX-003", "Alpha Driver",
                    ProductCategory.TOOLS, 15000, true);

            addProduct(products, "FIX-004", "Alpha Hidden",
                    ProductCategory.TOOLS, 3000, false);

            addProduct(products, "FIX-005", "A+B Adapter",
                    ProductCategory.ELECTRONICS, 5000, true);

            addProduct(products, "FIX-006", "AB Adapter",
                    ProductCategory.ELECTRONICS, 6000, true);

            addProduct(products, "FIX-007", "Alpha Notebook",
                    ProductCategory.OFFICE, 1200, true);

            ProductCategory[] categories = ProductCategory.values();

            for (int i = 1; i <= 50000; i++) {
                String name = String.format(
                        Locale.ROOT, "Item %05d", i
                );

                addProduct(
                        products,
                        String.format(Locale.ROOT, "GEN-%05d", i),
                        name,
                        categories[(i - 1) % categories.length],
                        100 + (i % 100000),
                        true
                );
            }

            repository.saveAll(products);

            System.out.println("Seeded products: " + repository.count());
        };
    }

    private void addProduct(
            List<Product> products,
            String id,
            String name,
            ProductCategory category,
            int priceCents,
            boolean active
    ) {
        Product product = new Product(
                name,
                name.toLowerCase(Locale.ROOT),
                category,
                priceCents,
                active
        );

        product.setId(id);
        products.add(product);
    }
}
