package com.bxv.store.userregistration;

public interface UserRepository {
    public boolean save(User user);
    public void checkIfUserIsSaved(User user);

}
