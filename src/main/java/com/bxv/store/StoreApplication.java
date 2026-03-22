package com.bxv.store;

import com.bxv.store.services.ProductService;
import com.bxv.store.services.UserService;
import com.bxv.store.services.WishListService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        var userService = context.getBean(UserService.class);
        // userService.persistRelated();
        // userService.deleteRelated();
        // userService.updateProductPrices();
        // userService.updateProductName();
        // userService.fetchProducts();
        // userService.fetchProductsByCriteria();
        // userService.fetchProductsBySpecification("titan", null, null);
        // userService.fetchSortedProducts();
        // userService.fetchPaginatedProducts(0, 10);
        // userService.findProductsByCategory();
        userService.findProductsByCategorySpecification();

        // userService.fetchUserByEmail();
        // userService.fetchUsers();
        // userService.fetchProductsWithPrice();
        // userService.fetchProfilesWithLoyaltyPointsInRange();
        // userService.fetchProfilesWithLoyaltyPointsGreaterThan();
        var productService = context.getBean(ProductService.class);
        // productService.persistNewProduct();
        // productService.persistNewProductToExistingCategory();
        // productService.deleteAProduct();


        var wishListService = context.getBean(WishListService.class);
        // wishListService.addAllProductsToWishList();

    }

}
