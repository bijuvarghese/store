package com.bxv.store.userregistration;

import java.util.Random;

public class User {
    private long id;
    private String name;
    private String emailId;
    private String password;

    public User(String name, String emailId, String password) {
        this.name = name;
        this.emailId = emailId;
        this.password = password;
        this.id = 20;
    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }
}
