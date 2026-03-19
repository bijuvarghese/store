package com.bxv.store.services;

import com.bxv.store.entities.Product;
import com.bxv.store.entities.Wishlist;
import com.bxv.store.repositories.ProductRepository;
import com.bxv.store.repositories.UserRepository;
import com.bxv.store.repositories.WishlistRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class WishListService {
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final WishlistRepository wishlistRepository;


    @Transactional
    public void addAllProductsToWishList() {
        var user = userRepository.findById(4L).orElseThrow();
        var products = productRepository.findAll();
        System.out.println(products);

        for(Product product: products) {
            user.addProduct(product);
        }
        userRepository.save(user);

    }
}
