package com.example.banking.repositories;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.banking.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
	boolean existsByIdempotencyKey(String idempotencyKey);
}