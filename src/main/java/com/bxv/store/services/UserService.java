package com.bxv.store.services;

import com.bxv.store.entities.Address;
import com.bxv.store.entities.User;
import com.bxv.store.repositories.AddressRepository;
import com.bxv.store.repositories.ProfileRepository;
import com.bxv.store.repositories.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final EntityManager entityManager;
    private final ProfileRepository profileRepository;
    private final AddressRepository addressRepository;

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
        var user = User.builder()
                .name("Bandi")
                .email("bondi@b.com")
                .password("sari")
                .build();
        var address = Address.builder()
                .city("Irvine")
                .state("Texas")
                .street("2529 W Royal")
                .zip("75066")
                .build();

        user.addAddress(address);

        userRepository.save(user);
    }

    @Transactional
    public void deleteRelated() {
        var user = userRepository.findById(6L).orElseThrow();
        var address = user.getAddresses().getFirst();
        user.removeAddress(address);
        userRepository.save(user);
    }

}
