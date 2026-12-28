package com.example.banking.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "owner_name")
    private String ownerName;

    @Column(name = "account_number")
    private String accountNumber;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    public UUID getId() { 
		return id; 
	}

    public String getOwnerName() { 
		return ownerName; 
	}

    public void setOwnerName(String ownerName) { 
		this.ownerName = ownerName; 
	}

    public String getAccountNumber() { 
		return accountNumber; 
	}

    public void setAccountNumber(String accountNumber) { 
		this.accountNumber = accountNumber; 
	}

    public Instant getCreatedAt() { 
		return createdAt; 
	}
}