package com.banking.service;

import com.banking.model.Account;
import com.banking.model.Transaction;
import com.banking.model.User;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public Account createAccount(User user, Account.AccountType type) {
        Account account = new Account();
        account.setUser(user);
        account.setAccountType(type);
        account.setAccountNumber("ACC" + System.currentTimeMillis());
        account.setBalance(BigDecimal.ZERO);
        return accountRepository.save(account);
    }

    public List<Account> getUserAccounts(User user) {
        return accountRepository.findByUser(user);
    }

    public Optional<Account> findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }

    @Transactional
    public Transaction deposit(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found!"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Amount must be greater than zero!");

        BigDecimal newBalance = account.getBalance().add(amount);
        account.setBalance(newBalance);
        accountRepository.save(account);

        return saveTransaction(account, Transaction.TransactionType.DEPOSIT,
                amount, newBalance, "Deposit");
    }

    @Transactional
    public Transaction withdraw(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found!"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Amount must be greater than zero!");

        if (account.getBalance().compareTo(amount) < 0)
            throw new RuntimeException("Insufficient funds! Available: Rs. " + account.getBalance());

        BigDecimal newBalance = account.getBalance().subtract(amount);
        account.setBalance(newBalance);
        accountRepository.save(account);

        return saveTransaction(account, Transaction.TransactionType.WITHDRAWAL,
                amount, newBalance, "Withdrawal");
    }

    @Transactional
    public void transfer(String fromNumber, String toNumber, BigDecimal amount) {
        Account from = accountRepository.findByAccountNumber(fromNumber)
                .orElseThrow(() -> new RuntimeException("Source account not found!"));
        Account to = accountRepository.findByAccountNumber(toNumber)
                .orElseThrow(() -> new RuntimeException("Destination account not found!"));

        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Amount must be greater than zero!");

        if (from.getBalance().compareTo(amount) < 0)
            throw new RuntimeException("Insufficient funds! Available: Rs. " + from.getBalance());

        BigDecimal fromBalance = from.getBalance().subtract(amount);
        BigDecimal toBalance = to.getBalance().add(amount);

        from.setBalance(fromBalance);
        to.setBalance(toBalance);
        accountRepository.save(from);
        accountRepository.save(to);

        saveTransaction(from, Transaction.TransactionType.TRANSFER_OUT,
                amount, fromBalance, "Transfer to " + toNumber);
        saveTransaction(to, Transaction.TransactionType.TRANSFER_IN,
                amount, toBalance, "Transfer from " + fromNumber);
    }

    public List<Transaction> getStatement(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found!"));
        return transactionRepository.findByAccountOrderByCreatedAtDesc(account);
    }

    private Transaction saveTransaction(Account account, Transaction.TransactionType type,
                                        BigDecimal amount, BigDecimal balanceAfter, String desc) {
        Transaction tx = new Transaction();
        tx.setAccount(account);
        tx.setTransactionType(type);
        tx.setAmount(amount);
        tx.setBalanceAfter(balanceAfter);
        tx.setReferenceNumber("REF" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        tx.setDescription(desc);
        return transactionRepository.save(tx);
    }
}