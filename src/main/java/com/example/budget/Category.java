package com.example.budget;

public class Category {
    private String name;
    private double plannedAmount;
    private double spentAmount;

    public Category(String name, double plannedAmount, double spentAmount) {
        this.name = name;
        this.plannedAmount = plannedAmount;
        this.spentAmount = spentAmount;
    }

    public String getName() { return name; }
    public double getPlannedAmount() { return plannedAmount; }
    public double getSpentAmount() { return spentAmount; }
    public double getRemaining() { return plannedAmount - spentAmount; }
}
