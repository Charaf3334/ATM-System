package com.example.banking.repositories;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.banking.model.Account;

public interface AccountRepository extends JpaRepository<Account, UUID> {
	boolean existsByOwnerName(String ownerName);
}