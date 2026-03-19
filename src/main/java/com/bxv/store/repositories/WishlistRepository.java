package com.bxv.store.repositories;

import com.bxv.store.entities.Wishlist;
import org.springframework.data.repository.CrudRepository;

public interface WishlistRepository extends CrudRepository<Wishlist, Long> {
}
