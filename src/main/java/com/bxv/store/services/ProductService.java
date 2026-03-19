package com.bxv.store.services;

import com.bxv.store.entities.Category;
import com.bxv.store.entities.Product;
import com.bxv.store.repositories.CategoryRepository;
import com.bxv.store.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@AllArgsConstructor
@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public void persistNewProduct() {
        var category = Category.builder()
                .name("Tools 2")
                .build();
        var product = Product.builder()
                .price(BigDecimal.valueOf(10.0))
                .name("Hammer 2")
                .description("for nailing")
                .category(category)
                .build();
        productRepository.save(product);
    }

    @Transactional
    public void persistNewProductToExistingCategory() {
        var category = categoryRepository.findById((byte) 1).orElseThrow();
        var product = Product.builder()
                .price(BigDecimal.valueOf(10.0))
                .name("Hammer Drill")
                .description("for nailing drill")
                .category(category)
                .build();
        productRepository.save(product);
    }

    public void deleteAProduct() {
        productRepository.deleteById(6L);
    }
}
