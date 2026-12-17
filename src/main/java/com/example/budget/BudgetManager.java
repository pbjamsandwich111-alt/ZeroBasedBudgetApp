package com.example.budget;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

// This class contains the main budget calculations and database actions.
@Service
public class BudgetManager {
    private final JdbcTemplate jdbc;

    public BudgetManager(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void createUser(String username, double income) {
        jdbc.update("INSERT INTO app_user(username, income) VALUES (?, ?)", username, income);
    }

    public boolean userExists(String username) {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM app_user WHERE username = ?", Integer.class, username);
        return count != null && count > 0;
    }

    public User getUser(String username) {
        return jdbc.queryForObject(
            "SELECT username, income FROM app_user WHERE username = ?",
            (rs, row) -> new User(rs.getString("username"), rs.getDouble("income")), username);
    }

    public void updateIncome(String username, double income) {
        jdbc.update("UPDATE app_user SET income = ? WHERE username = ?", income, username);
    }

    public void addCategory(String username, String name, double amount) {
        jdbc.update("INSERT INTO budget_category(username, name, planned) VALUES (?, ?, ?)",
            username, name, amount);
    }

    public void addExpense(String username, String description, double amount, ExpenseType type) {
        jdbc.update("INSERT INTO expense(username, description, amount, type_name) VALUES (?, ?, ?, ?)",
            username, description, amount, type.name());
    }

    public List<Category> getCategories(String username) {
        return jdbc.query(
            "SELECT c.name, c.planned, COALESCE(SUM(e.amount), 0) AS spent " +
            "FROM budget_category c LEFT JOIN expense e " +
            "ON c.username = e.username AND LOWER(c.name) = LOWER(e.type_name) " +
            "WHERE c.username = ? GROUP BY c.id, c.name, c.planned ORDER BY c.id",
            (rs, row) -> new Category(rs.getString("name"), rs.getDouble("planned"), rs.getDouble("spent")),
            username);
    }

    public List<Expense> getExpenses(String username) {
        return jdbc.query(
            "SELECT id, username, description, amount, type_name FROM expense WHERE username = ? ORDER BY id DESC",
            (rs, row) -> new Expense(rs.getInt("id"), rs.getString("username"),
                rs.getString("description"), rs.getDouble("amount"),
                ExpenseType.valueOf(rs.getString("type_name"))), username);
    }

    public Budget getBudget(String username) {
        User user = getUser(username);
        Double assigned = jdbc.queryForObject(
            "SELECT COALESCE(SUM(planned), 0) FROM budget_category WHERE username = ?",
            Double.class, username);
        Double spent = jdbc.queryForObject(
            "SELECT COALESCE(SUM(amount), 0) FROM expense WHERE username = ?",
            Double.class, username);
        return new Budget(user.getMonthlyIncome(), assigned == null ? 0 : assigned, spent == null ? 0 : spent);
    }
}
