package com.bxv.store.services;

import com.bxv.store.dtos.UserSummary;
import com.bxv.store.entities.*;
import com.bxv.store.repositories.*;
import com.bxv.store.repositories.specifications.ProductSpec;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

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

        if (entityManager.contains(user)) {
            System.out.println("persistent");
        } else {
            System.out.println("transient or detached");
        }
        userRepository.save(user);
        if (entityManager.contains(user)) {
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
        for (int i = 1; i <= 10; i++) {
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
                    .loyaltyPoints(5000 + i * 10)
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
        productRepository.updatePriceByCategory(BigDecimal.valueOf(100L), (byte) 1);
    }

    @Transactional
    public void updateProductName() {
        productRepository.updateProductName("Hammer Drill with titan", 2L);
    }

    public void fetchProducts() {
//        Category category = categoryRepository.findById((byte)1L).orElseThrow();
//        var products = productRepository.findByCategory(category);

        var product = new Product();
        product.setName("titan");
        var matcher = ExampleMatcher.matching()
                .withIncludeNullValues()
                .withIgnorePaths("id", "description")
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);
        var example = Example.of(product, matcher);
        var products = productRepository.findAll(example);
        System.out.println(products);
        products.forEach(prdt -> System.out.println(prdt.getPrice()));
    }

    public void fetchProductsByCriteria() {
        var products = productRepository.findProductsByCriteria("titan", BigDecimal.valueOf(90L), null);
        products.forEach(prdt -> System.out.println(prdt.getPrice()));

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

    @Transactional
    public void fetchProfilesWithLoyaltyPointsInRange() {
        for (Profile profile : profileRepository.findProfilesWithLoyaltyPointsInRange(5000, 5040)) {
            System.out.println("----");
            System.out.println(profile.getBio());
        }

    }

    @Transactional
    public void fetchProfilesWithLoyaltyPointsGreaterThan() {
        for (UserSummary summary : userRepository.findUserWithLoyaltyPointsGreaterThanAndOrderByEmail(5050)) {
            // System.out.println("----");
            System.out.println(summary.getId() + "--" + summary.getEmail());

            /*
            Before N+1 fix
            Hibernate: select p1_0.id,p1_0.bio,p1_0.date_of_birth,p1_0.loyalty_points,p1_0.phone_number from profile p1_0 where p1_0.loyalty_points>?
Hibernate: select u1_0.id,u1_0.email_id,u1_0.name,u1_0.password,p1_0.id,p1_0.bio,p1_0.date_of_birth,p1_0.loyalty_points,p1_0.phone_number from users u1_0 left join profile p1_0 on u1_0.id=p1_0.id where u1_0.id=?
28--javdi@b.com
After fix
Hibernate: select p1_0.id,p1_0.bio,p1_0.date_of_birth,p1_0.loyalty_points,p1_0.phone_number,u1_0.id,u1_0.email_id,u1_0.name,u1_0.password from profile p1_0 join users u1_0 on u1_0.id=p1_0.id where p1_0.loyalty_points>? order by u1_0.email_id
29--javdi10@b.com
             */
        }


    }

    public void fetchProductsBySpecification(String name, BigDecimal minPrice, BigDecimal maxPrice, Category category) {
        Specification<Product> spec = null;

        if (name != null) {
            spec = Specification.where(ProductSpec.hasName(name));
        }
        if (minPrice != null) {
            spec = (spec == null)
                    ? Specification.where(ProductSpec.hasPriceGreaterThanOrEqualTo(minPrice))
                    : spec.and(ProductSpec.hasPriceGreaterThanOrEqualTo(minPrice));
        }
        if (maxPrice != null) {
            spec = (spec == null)
                    ? Specification.where(ProductSpec.hasPriceLessThanOrEqualTo(maxPrice))
                    : spec.and(ProductSpec.hasPriceLessThanOrEqualTo(maxPrice));
        }

        if (category != null) {
            spec = (spec == null)
                    ? Specification.where(ProductSpec.hasCategory(category))
                    : spec.and(ProductSpec.hasCategory(category));
        }

        if (spec == null) {
            productRepository.findAll()
                    .forEach(p -> System.out.println(p.getName()));
        } else {
            productRepository.findAll(spec)
                    .forEach(p -> System.out.println(p.getName()));
        }

    }

    public void fetchSortedProducts() {
        var sort = Sort.by("name").and(
                Sort.by("price").descending()
        );

        List<Product> products = productRepository.findAll(sort);

        products.forEach(product -> System.out.println(product.getName() + "--" + product.getPrice()));
    }

    public void fetchPaginatedProducts(int pageNum, int size) {
        var pageRequest = PageRequest.of(pageNum, size);
        Page<Product> page = productRepository.findAll(pageRequest);

        var products = page.getContent();
        products.forEach(product -> System.out.println(product.getName() + "--" + product.getPrice()));

        var totalPages = page.getTotalPages();
        var totalElements = page.getTotalElements();

        System.out.println(totalPages + "---" + totalElements);
    }

    public void findProductsByCategory() {
                Category category = categoryRepository.findById((byte)1L).orElseThrow();
        var products = productRepository.findProductsByCategory(category);
        products.forEach(prdt -> System.out.println(prdt.getPrice()));


    }

    public void findProductsByCategorySpecification() {
        Category category = categoryRepository.findById((byte)1L).orElseThrow();
        this.fetchProductsBySpecification(
                null,
                null,
                null,
                category
        );
        // products.forEach(prdt -> System.out.println(prdt.getPrice()));


    }
}
