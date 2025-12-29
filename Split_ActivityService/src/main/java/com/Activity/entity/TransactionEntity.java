package com.Activity.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "transactions")
@Data
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    private Long fromUser;
    private Long toUser;

    private BigDecimal amount;

    private Long groupId;
    private Long expenseId;

    private String status; // OWED, PAID

    private LocalDateTime createdAt = LocalDateTime.now();
}

