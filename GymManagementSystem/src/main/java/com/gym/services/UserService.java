package com.gym.services;

import com.gym.dao.UserDAO;
import com.gym.models.*;
import com.gym.utils.BCryptUtil;
import com.gym.utils.Logger;

import java.util.List;

public class UserService {
    private final UserDAO userDAO = new UserDAO();

    public User register(String username, String password, String email, String phone, String address, String role) {
        if (userDAO.findByUsername(username) != null) {
            Logger.warn("Username already exists: " + username);
            return null;
        }
        String hash = BCryptUtil.hash(password);
        User user = switch (role) {
            case "Admin" -> new Admin(null, username, hash, email, phone, address);
            case "Trainer" -> new Trainer(null, username, hash, email, phone, address);
            default -> new Member(null, username, hash, email, phone, address);
        };
        return userDAO.create(user);
    }

    public User login(String username, String password) {
        User user = userDAO.findByUsername(username);
        if (user != null && BCryptUtil.check(password, user.getPasswordHash())) {
            Logger.info("User logged in: " + username);
            return user;
        }
        Logger.warn("Invalid login attempt for " + username);
        return null;
    }

    public List<User> listAllUsers() { return userDAO.findAll(); }

    public boolean deleteUser(int id) { return userDAO.deleteById(id); }
}
