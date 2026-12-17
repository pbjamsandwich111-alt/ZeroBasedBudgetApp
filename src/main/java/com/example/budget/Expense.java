package com.example.budget;

public class Expense extends Transaction {
    private int id;
    private String username;
    private ExpenseType type;

    public Expense(int id, String username, String description, double amount, ExpenseType type) {
        super(description, amount);
        this.id = id;
        this.username = username;
        this.type = type;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public ExpenseType getType() { return type; }
}
