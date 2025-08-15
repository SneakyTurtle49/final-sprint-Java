package com.gym.models;

public class Admin extends User {
    public Admin() {}
    public Admin(Integer id, String username, String passwordHash, String email, String phone, String address) {
        super(id, username, passwordHash, email, phone, address, "Admin");
    }
}
