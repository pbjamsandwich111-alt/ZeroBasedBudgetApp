package com.example.budget;

public class Budget {
    private double monthlyIncome;
    private double assignedTotal;
    private double spentTotal;

    public Budget(double monthlyIncome, double assignedTotal, double spentTotal) {
        this.monthlyIncome = monthlyIncome;
        this.assignedTotal = assignedTotal;
        this.spentTotal = spentTotal;
    }

    public double getMonthlyIncome() { return monthlyIncome; }
    public double getAssignedTotal() { return assignedTotal; }
    public double getSpentTotal() { return spentTotal; }
    public double getUnassigned() { return monthlyIncome - assignedTotal; }
}
