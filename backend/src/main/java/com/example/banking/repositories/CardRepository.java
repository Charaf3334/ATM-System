package com.example.banking.repositories;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.banking.model.Card;
import java.util.Optional;
import java.util.List;

public interface CardRepository extends JpaRepository<Card, UUID> {
	Optional<Card> findByCardNumber(String cardNumber);
	List<Card> findByAccountId(UUID accountId);
}