package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.app.entity.User;
import com.app.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // 🟢 Show Registration Form
    @GetMapping("register")
    public String showForm(Model model) {
        model.addAttribute("user", new User());

        // 🔹 Add static QR info (can be dynamic later)
        model.addAttribute("upiId", "yourupi@okaxis");
        model.addAttribute("amount", 499);

        return "register";
    }

    // 🟢 Handle Form Submission
    @PostMapping("register")
    public String registerUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult result,
            Model model) {

        // 🔴 Validation Errors
        if (result.hasErrors()) {
            return "register";
        }

        // 🔴 Transaction ID Validation
        if (user.getTransactionId() == null || user.getTransactionId().trim().isEmpty()) {
            model.addAttribute("error", "Please complete payment and enter Transaction ID (UTR)");
            return "register";
        }

        try {
            service.save(user);
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Something went wrong. Try again!");
            return "register";
        }

        return "redirect:/success";
    }

    // 🟢 Success Page
    @GetMapping("success")
    public String successPage() {
        return "success";
    }
}