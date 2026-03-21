package com.bxv.store.repositories;

import com.bxv.store.dtos.ProductSummary;
import com.bxv.store.dtos.ProductSummaryDTO;
import com.bxv.store.entities.Category;
import com.bxv.store.entities.Product;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends CrudRepository<Product, Long> {

    List<Product> findByName(String name);
    List<Product> findByNameLike(String name);

    @Modifying
    @Query("update Product p set p.price = :newPrice where p.category.id = :categoryId")
    void updatePriceByCategory(BigDecimal newPrice, Byte categoryId);

    @Modifying
    @Query("update Product  p set p.name = :name where p.id = :productId")
    void updateProductName(String name, Long productId);

    @Query("select new com.bxv.store.dtos.ProductSummaryDTO(p.id, p.name) from Product p where p.category = :category")
    List<ProductSummaryDTO> findByCategory(@Param("category") Category category);

    @Procedure("findProductByPrice")
    List<Product> findProducts(BigDecimal min, BigDecimal max);
}
