package com.example.banking.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.banking.model.Entry;

public interface EntryRepository extends JpaRepository<Entry, Long> {}