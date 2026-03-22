package com.bxv.store.repositories;

import com.bxv.store.entities.Category;
import com.bxv.store.entities.Product;

import java.math.BigDecimal;
import java.util.List;

public interface ProductCriteriaRepository {

    List<Product> findProductsByCriteria(String name, BigDecimal minPrice, BigDecimal maxPrice);
    List<Product> findProductsByCategory(Category category);
}
