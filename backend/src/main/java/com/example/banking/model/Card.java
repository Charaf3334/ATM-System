package com.example.banking.model;

import jakarta.persistence.*;
import java.util.UUID;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "cards")
public class Card {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id")
    private Account account;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "card_number", length = 16)
    private String cardNumber;

    @Column(name = "pin_hash")
    private String pinHash;

    @Column(name = "failed_attempts")
    private int failedAttempts;

    public UUID getId() { 
		return id; 
	}

    public Account getAccount() { 
		return account; 
	}

    public void setAccount(Account account) { 
		this.account = account; 
	}

    public String getCardNumber() { 
		return cardNumber; 
	}

    public void setCardNumber(String cardNumber) { 
		this.cardNumber = cardNumber; 
	}

    public String getPinHash() { 
		return pinHash; 
	}

    public void setPinHash(String pinHash) { 
		this.pinHash = pinHash; 
	}

    public int getFailedAttempts() { 
		return failedAttempts; 
	}

    public void setFailedAttempts(int failedAttempts) { 
		this.failedAttempts = failedAttempts; 
	}
}