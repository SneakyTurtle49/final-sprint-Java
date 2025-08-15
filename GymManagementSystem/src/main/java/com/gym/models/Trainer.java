package com.gym.models;

public class Trainer extends User {
    public Trainer() {}
    public Trainer(Integer id, String username, String passwordHash, String email, String phone, String address) {
        super(id, username, passwordHash, email, phone, address, "Trainer");
    }
}
