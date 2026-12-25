package com.example.banking.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "entries")
public class Entry {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transaction_id")
    private Transaction transaction;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    public Long getId() { 
		return id; 
	}

    public Transaction getTransaction() { 
		return transaction; 
	}

    public void setTransaction(Transaction transaction) { 
		this.transaction = transaction; 
	}

    public Account getAccount() { 
		return account; 
	}

    public void setAccount(Account account) { 
		this.account = account; 
	}

    public BigDecimal getAmount() { 
		return amount; 
	}

    public void setAmount(BigDecimal amount) { 
		this.amount = amount; 
	}
}