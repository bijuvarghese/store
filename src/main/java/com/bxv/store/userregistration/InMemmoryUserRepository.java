package com.bxv.store.userregistration;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
public class InMemmoryUserRepository implements UserRepository {

    private final HashMap<String, User> data;

    public InMemmoryUserRepository() {
        this.data = new HashMap<String, User>();
    }

    @Override
    public boolean save(User user) {
        if(this.data.get(user.getEmailId()) == null) {
            this.data.put(user.getEmailId(), user);
            System.out.println("Saving User:" + user.getName());
            return true;
        } else {
            System.out.println("Error saving user: user already exists");
            return false;
        }

    }

    @Override
    public void checkIfUserIsSaved(User user) {
        if (this.data.get(user.getEmailId()) != null) {
            System.out.println("Verified: User is saved");
        }
    }

}
