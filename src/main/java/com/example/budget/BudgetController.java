package com.example.budget;

import java.util.Arrays;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BudgetController {
    private final BudgetManager manager;

    public BudgetController(BudgetManager manager) {
        this.manager = manager;
    }

    @GetMapping("/")
    public String home() { return "index"; }

    @PostMapping("/create-user")
    public String createUser(@RequestParam String username,
                             @RequestParam double income, Model model) {
        username = username.trim();
        if (username.isEmpty() || income <= 0) {
            model.addAttribute("message", "Enter a username and an income greater than zero.");
            return "index";
        }
        try {
            manager.createUser(username, income);
        } catch (DuplicateKeyException ex) {
            model.addAttribute("message", "That username already exists. Please choose another one.");
            return "index";
        }
        return "redirect:/budget/" + username;
    }

    @GetMapping("/budget/{username}")
    public String showBudget(@PathVariable String username, Model model) {
        if (!manager.userExists(username)) return "redirect:/";
        model.addAttribute("username", username);
        model.addAttribute("user", manager.getUser(username));
        model.addAttribute("budget", manager.getBudget(username));
        model.addAttribute("categories", manager.getCategories(username));
        model.addAttribute("expenses", manager.getExpenses(username));
        model.addAttribute("types", Arrays.asList(ExpenseType.values()));
        return "budget";
    }

    @PostMapping("/budget/{username}/income")
    public String updateIncome(@PathVariable String username, @RequestParam double income) {
        if (manager.userExists(username) && income > 0) manager.updateIncome(username, income);
        return "redirect:/budget/" + username;
    }

    @PostMapping("/budget/{username}/category")
    public String addCategory(@PathVariable String username, @RequestParam String name,
                              @RequestParam double amount, Model model) {
        if (manager.userExists(username) && !name.trim().isEmpty() && amount >= 0) {
            manager.addCategory(username, name.trim(), amount);
        }
        return "redirect:/budget/" + username;
    }

    @PostMapping("/budget/{username}/expense")
    public String addExpense(@PathVariable String username, @RequestParam String description,
                             @RequestParam double amount, @RequestParam ExpenseType type) {
        if (manager.userExists(username) && !description.trim().isEmpty() && amount > 0) {
            manager.addExpense(username, description.trim(), amount, type);
        }
        return "redirect:/budget/" + username;
    }
}
