package com.gym.models;

public class Member extends User {
    public Member() {}
    public Member(Integer id, String username, String passwordHash, String email, String phone, String address) {
        super(id, username, passwordHash, email, phone, address, "Member");
    }
}
