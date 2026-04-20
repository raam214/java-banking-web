package com.banking.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    public enum TransactionType { DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false)
    private TransactionType transactionType;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "balance_after", nullable = false, precision = 15, scale = 2)
    private BigDecimal balanceAfter;

    @Column(name = "reference_number", unique = true, nullable = false)
    private String referenceNumber;

    private String description;

    @ManyToOne
    @JoinColumn(name = "related_account_id")
    private Account relatedAccount;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public Transaction() {}

    public Long getId()                                { return id; }
    public void setId(Long id)                         { this.id = id; }
    public Account getAccount()                        { return account; }
    public void setAccount(Account account)            { this.account = account; }
    public TransactionType getTransactionType()        { return transactionType; }
    public void setTransactionType(TransactionType t)  { this.transactionType = t; }
    public BigDecimal getAmount()                      { return amount; }
    public void setAmount(BigDecimal amount)           { this.amount = amount; }
    public BigDecimal getBalanceAfter()                { return balanceAfter; }
    public void setBalanceAfter(BigDecimal b)          { this.balanceAfter = b; }
    public String getReferenceNumber()                 { return referenceNumber; }
    public void setReferenceNumber(String ref)         { this.referenceNumber = ref; }
    public String getDescription()                     { return description; }
    public void setDescription(String d)               { this.description = d; }
    public Account getRelatedAccount()                 { return relatedAccount; }
    public void setRelatedAccount(Account a)           { this.relatedAccount = a; }
    public LocalDateTime getCreatedAt()                { return createdAt; }
    public void setCreatedAt(LocalDateTime c)          { this.createdAt = c; }
}