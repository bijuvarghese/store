package com.bxv.store.repositories;

import com.bxv.store.dtos.UserSummary;
import com.bxv.store.entities.Profile;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProfileRepository extends CrudRepository<Profile, Long> {

    @Query("select p from Profile p where p.loyaltyPoints between :min and :max")
    List<Profile> findProfilesWithLoyaltyPointsInRange(Integer min, Integer max);

    @EntityGraph(attributePaths = {"user"})
    @Query("select p.user.id as id, p.user.email as email from Profile p where p.loyaltyPoints > :loyaltyPoints order by p.user.email")
    List<UserSummary> findProfilesWithLoyaltyPointsGreaterThanAndOrderByEmail(Integer loyaltyPoints);

}