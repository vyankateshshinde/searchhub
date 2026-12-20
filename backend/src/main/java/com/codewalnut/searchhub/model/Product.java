
package com.codewalnut.searchhub.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "products")
public class Product {

    @Id
    private String id;

    private String name;

    private String nameKey;

    private ProductCategory category;

    private int priceCents;

    private boolean active;

    public Product() {
    }

    public Product(String name, String nameKey,
                   ProductCategory category, int priceCents,
                   boolean active) {
        this.name = name;
        this.nameKey = nameKey;
        this.category = category;
        this.priceCents = priceCents;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getNameKey() {
        return nameKey;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public int getPriceCents() {
        return priceCents;
    }

    public boolean isActive() {
        return active;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNameKey(String nameKey) {
        this.nameKey = nameKey;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public void setPriceCents(int priceCents) {
        this.priceCents = priceCents;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
