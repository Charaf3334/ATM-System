package com.example.banking.repositories;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.banking.model.Card;
import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;

public interface CardRepository extends JpaRepository<Card, UUID> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	Optional<Card> findByCardNumber(String cardNumber);

	List<Card> findByAccountId(UUID accountId);
}