package com.example.banking.repositories;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.banking.model.Entry;

public interface EntryRepository extends JpaRepository<Entry, Long> {

	@Query("SELECT COALESCE(SUM(e.amount), 0) FROM Entry e WHERE e.account.id = :accountId")
	BigDecimal balance(@Param("accountId") UUID accountId);

	List<Entry> findByAccountIdOrderByIdDesc(UUID accountId);

	Entry findByTransactionIdAndAccountIdNot(UUID transactionId, UUID accountId);

}