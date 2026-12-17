package com.example.budget;

public class User {
    private String username;
    private double monthlyIncome;

    public User(String username, double monthlyIncome) {
        this.username = username;
        this.monthlyIncome = monthlyIncome;
    }

    public String getUsername() { return username; }
    public double getMonthlyIncome() { return monthlyIncome; }
}
