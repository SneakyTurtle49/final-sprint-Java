package com.gym.app;

import com.gym.models.*;
import com.gym.services.*;
import com.gym.utils.Logger;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class GymApp {
    private final Scanner in = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final MembershipService membershipService = new MembershipService();
    private final WorkoutClassService classService = new WorkoutClassService();
    private final MerchService merchService = new MerchService();

    public static void main(String[] args) {
        Logger.info("GymApp started");
        new GymApp().run();
    }

    private void run() {
        while (true) {
            System.out.println("\n=== Gym Management System ===");
            System.out.println("1) Register");
            System.out.println("2) Login");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            switch (in.nextLine().trim()) {
                case "1" -> registerFlow();
                case "2" -> loginFlow();
                case "0" -> {
                    System.out.println("Goodbye!");
                    Logger.info("GymApp exited");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void registerFlow() {
        System.out.println("\n-- Register --");
        System.out.print("Username: "); String u = in.nextLine().trim();
        System.out.print("Password: "); String p = in.nextLine().trim();
        System.out.print("Email: "); String e = in.nextLine().trim();
        System.out.print("Phone: "); String ph = in.nextLine().trim();
        System.out.print("Address: "); String ad = in.nextLine().trim();
        System.out.print("Role (Admin/Trainer/Member): "); String r = in.nextLine().trim();
        User created = userService.register(u, p, e, ph, ad, r);
        System.out.println(created != null ? "Registered: " + created : "Registration failed.");
    }

    private void loginFlow() {
        System.out.println("\n-- Login --");
        System.out.print("Username: "); String u = in.nextLine().trim();
        System.out.print("Password: "); String p = in.nextLine().trim();
        User user = userService.login(u, p);
        if (user == null) {
            System.out.println("Invalid credentials.");
            return;
        }
        switch (user.getRole()) {
            case "Admin" -> adminMenu((Admin) user);
            case "Trainer" -> trainerMenu((Trainer) user);
            default -> memberMenu((Member) user);
        }
    }

    // ===== Menus =====

    private void adminMenu(Admin admin) {
        while (true) {
            System.out.println("\n-- Admin Menu --");
            System.out.println("1) View all users");
            System.out.println("2) Delete user");
            System.out.println("3) View memberships & total revenue");
            System.out.println("4) Add merch item");
            System.out.println("5) List merch & total stock value");
            System.out.println("0) Logout");
            System.out.print("Choose: ");
            switch (in.nextLine().trim()) {
                case "1" -> {
                    List<User> users = userService.listAllUsers();
                    users.forEach(System.out::println);
                }
                case "2" -> {
                    System.out.print("User ID to delete: ");
                    int id = Integer.parseInt(in.nextLine().trim());
                    System.out.println(userService.deleteUser(id) ? "Deleted." : "Delete failed.");
                }
                case "3" -> {
                    membershipService.listAll().forEach(System.out::println);
                    System.out.println("Total revenue: " + membershipService.totalRevenue());
                }
                case "4" -> addMerchFlow();
                case "5" -> {
                    merchService.listAll().forEach(System.out::println);
                    System.out.println("Total stock value: " + merchService.totalStockValue());
                }
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void trainerMenu(Trainer t) {
        while (true) {
            System.out.println("\n-- Trainer Menu --");
            System.out.println("1) Create class");
            System.out.println("2) Update class");
            System.out.println("3) Delete class");
            System.out.println("4) List my classes");
            System.out.println("5) Purchase membership");
            System.out.println("6) View merch");
            System.out.println("0) Logout");
            System.out.print("Choose: ");
            switch (in.nextLine().trim()) {
                case "1" -> createClassFlow(t.getId());
                case "2" -> updateClassFlow(t.getId());
                case "3" -> deleteClassFlow();
                case "4" -> classService.listByTrainer(t.getId()).forEach(System.out::println);
                case "5" -> purchaseMembershipFlow(t.getId());
                case "6" -> merchService.listAll().forEach(System.out::println);
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void memberMenu(Member m) {
        while (true) {
            System.out.println("\n-- Member Menu --");
            System.out.println("1) Browse classes");
            System.out.println("2) View my membership expenses");
            System.out.println("3) Purchase membership");
            System.out.println("4) View merch");
            System.out.println("0) Logout");
            System.out.print("Choose: ");
            switch (in.nextLine().trim()) {
                case "1" -> classService.listAll().forEach(System.out::println);
                case "2" -> {
                    var list = membershipService.getMemberMemberships(m.getId());
                    list.forEach(System.out::println);
                    BigDecimal total = list.stream().map(Membership::getCost).reduce(BigDecimal.ZERO, BigDecimal::add);
                    System.out.println("Total spent: " + total);
                }
                case "3" -> purchaseMembershipFlow(m.getId());
                case "4" -> merchService.listAll().forEach(System.out::println);
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // ===== Flows =====

    private void addMerchFlow() {
        System.out.print("Name: "); String name = in.nextLine().trim();
        System.out.print("Type: "); String type = in.nextLine().trim();
        System.out.print("Price: "); BigDecimal price = new BigDecimal(in.nextLine().trim());
        System.out.print("Quantity: "); int qty = Integer.parseInt(in.nextLine().trim());
        var m = merchService.addItem(name, type, price, qty);
        System.out.println(m != null ? "Added: " + m : "Add failed");
    }

    private void createClassFlow(int trainerId) {
        System.out.print("Type: "); String type = in.nextLine().trim();
        System.out.print("Description: "); String desc = in.nextLine().trim();
        var c = classService.create(type, desc, trainerId);
        System.out.println(c != null ? "Created: " + c : "Create failed");
    }

    private void updateClassFlow(int trainerId) {
        System.out.print("Class ID: "); int id = Integer.parseInt(in.nextLine().trim());
        System.out.print("Type: "); String type = in.nextLine().trim();
        System.out.print("Description: "); String desc = in.nextLine().trim();
        System.out.println(classService.update(id, type, desc, trainerId) ? "Updated." : "Update failed.");
    }

    private void deleteClassFlow() {
        System.out.print("Class ID: "); int id = Integer.parseInt(in.nextLine().trim());
        System.out.println(classService.delete(id) ? "Deleted." : "Delete failed.");
    }

    private void purchaseMembershipFlow(int memberId) {
        System.out.print("Type: "); String type = in.nextLine().trim();
        System.out.print("Description: "); String desc = in.nextLine().trim();
        System.out.print("Cost: "); BigDecimal cost = new BigDecimal(in.nextLine().trim());
        var m = membershipService.purchaseMembership(memberId, type, desc, cost);
        System.out.println(m != null ? "Purchased: " + m : "Purchase failed");
    }
}
