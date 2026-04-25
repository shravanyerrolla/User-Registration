package com.app.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.app.entity.User;
import com.app.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User save(User user) {

        // 🔴 Validate Transaction ID (UTR)
        if (user.getTransactionId() == null || user.getTransactionId().isEmpty()) {
            throw new RuntimeException("Transaction ID is required");
        }

        // 🟢 Set Payment Details
        user.setPaymentStatus("PENDING"); // default status
        user.setPaymentDate(LocalDateTime.now());

        // 🟢 Static UPI ID (you can move to config later)
        user.setUpiId("yourupi@okaxis");

        // 🟢 QR Code Path (static for now)
        user.setQrCodePath("/qr.png");

        return repo.save(user);
    }
}