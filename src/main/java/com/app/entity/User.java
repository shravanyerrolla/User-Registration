package com.app.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String mobileNumber;
    private Integer yearOfPassedOut;
    private String qualification;
    private String jobType; 
   
    private String experienceLevel; 
    private Integer yearsOfExperience;
    private Double registrationFee = 499.0;


    @Column(unique = true)
    private String transactionId;

    // Payment Status
    private String paymentStatus = "PENDING";

    private LocalDateTime paymentDate;

    // UPI ID
    private String upiId;

    // QR Code path (optional if using Base64)
    private String qrCodePath;
}