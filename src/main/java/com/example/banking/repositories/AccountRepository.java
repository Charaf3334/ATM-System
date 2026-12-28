package com.example.banking.repositories;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.banking.model.Account;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, UUID> {

	boolean existsByOwnerNameIgnoreCase(String ownerName);

	Optional<Account> findByAccountNumber(String accountNumber);

	@Query(value = "SELECT * FROM accounts WHERE id = :id FOR NO KEY UPDATE", nativeQuery = true)
	Account lockById(@Param("id") UUID id);
}