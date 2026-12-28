package com.example.banking.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private TransactionType type;

    @Column(name = "idempotency_key")
    private String idempotencyKey;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    public UUID getId() { 
		return id; 
	}

    public TransactionType getType() { 
		return type; 
	}

    public void setType(TransactionType type) { 
		this.type = type; 
	}

    public String getIdempotencyKey() { 
		return idempotencyKey; 
	}

    public void setIdempotencyKey(String key) { 
		this.idempotencyKey = key; 
	}

    public Instant getCreatedAt() { 
		return createdAt; 
	}
}