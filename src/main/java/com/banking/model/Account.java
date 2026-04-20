package com.banking.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "accounts")
public class Account {

    public enum AccountType { SAVINGS, CURRENT }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number", unique = true, nullable = false)
    private String accountNumber;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false)
    private AccountType accountType;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(name = "is_active")
    private boolean active = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public Account() {}

    public Long getId()                            { return id; }
    public void setId(Long id)                     { this.id = id; }
    public String getAccountNumber()               { return accountNumber; }
    public void setAccountNumber(String n)         { this.accountNumber = n; }
    public User getUser()                          { return user; }
    public void setUser(User user)                 { this.user = user; }
    public AccountType getAccountType()            { return accountType; }
    public void setAccountType(AccountType type)   { this.accountType = type; }
    public BigDecimal getBalance()                 { return balance; }
    public void setBalance(BigDecimal balance)     { this.balance = balance; }
    public boolean isActive()                      { return active; }
    public void setActive(boolean active)          { this.active = active; }
    public LocalDateTime getCreatedAt()            { return createdAt; }
    public void setCreatedAt(LocalDateTime c)      { this.createdAt = c; }
}