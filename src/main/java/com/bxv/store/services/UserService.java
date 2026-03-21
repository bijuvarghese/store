package com.bxv.store.services;

import com.bxv.store.entities.*;
import com.bxv.store.repositories.*;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;

@AllArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final EntityManager entityManager;
    private final ProfileRepository profileRepository;
    private final AddressRepository addressRepository;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public void showEntityStates() {
        var user = User.builder()
                .name("Doe")
                .email("some@some.com")
                .password("pwd")
                .build();

        if(entityManager.contains(user)) {
            System.out.println("persistent");
        } else {
            System.out.println("transient or detached");
        }
        userRepository.save(user);
        if(entityManager.contains(user)) {
            System.out.println("persistent");
        } else {
            System.out.println("transient or detached");
        }

    }

    @Transactional
    public void showRelatedEntities() {
        var profile = profileRepository.findById(1L).orElseThrow();
        System.out.println(profile.getUser().getEmail());
    }

    public void fetchAddres() {
        addressRepository.findById(1L);
    }

    public void persistRelated() {
        for(int i = 1; i <= 10; i++) {
            var user = User.builder()
                    .name("Java-" + i)
                    .email("javdi@b.com")
                    .password("javi")
                    .build();
            var address = Address.builder()
                    .city("Irving" + "-" + i)
                    .state("Texas" + "-" + i)
                    .street("2539 W Royal" + "-" + i)
                    .zip("75066")
                    .build();
            var profile = Profile.builder()
                    .bio("I am profile")
                    .phoneNumber("45890000" + i)
                    .loyaltyPoints(5000 + i*10)
                    .user(user)
                    .build();
            user.addAddress(address);
            user.setProfile(profile);
            userRepository.save(user);
        }
    }

    @Transactional
    public void deleteRelated() {
        var user = userRepository.findById(6L).orElseThrow();
        var address = user.getAddresses().getFirst();
        user.removeAddress(address);
        userRepository.save(user);
    }

    @Transactional
    public void updateProductPrices() {
        productRepository.updatePriceByCategory(BigDecimal.valueOf(100L), (byte)1);
    }

    @Transactional
    public void updateProductName() {
        productRepository.updateProductName("Hammer Drill with titan", 2L);
    }

    public void fetchProducts() {
        Category category = categoryRepository.findById((byte)1L).orElseThrow();
        var products = productRepository.findByCategory(category);
        products.forEach(product -> System.out.println(product.getName()));
    }

    @Transactional
    public void fetchUserByEmail() {
        var user = userRepository.findByEmail("s@s.com").orElseThrow();
        System.out.println(user);
    }

    @Transactional
    public void fetchUsers() {
        var users = userRepository.findAllWithAddresses();
        users.forEach(user -> {
            System.out.println(user);
            user.getAddresses().forEach(System.out::println);
        });

    }

    @Transactional
    public void fetchProductsWithPrice() {
        for (Product product : productRepository.findProducts(BigDecimal.valueOf(10), BigDecimal.valueOf(100.0))) {
            System.out.println(product.getName());
        }

    }
}
