package com.michaelsemera.budgetsphere;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * User model representing a bank customer
 * 
 * @author Michael Semera
 */
class User {
    private final String userId;
    private final String email;
    private final String passwordHash;
    private final String firstName;
    private final String lastName;
    private final String address;
    private final LocalDateTime registrationDate;
    private LocalDateTime lastLogin;
    
    public User(String userId, String email, String passwordHash,
                String firstName, String lastName, String address) {
        this.userId = userId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.registrationDate = LocalDateTime.now();
        this.lastLogin = LocalDateTime.now();
    }
    
    public String getUserId() {
        return userId;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPasswordHash() {
        return passwordHash;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getAddress() {
        return address;
    }
    
    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }
    
    public LocalDateTime getLastLogin() {
        return lastLogin;
    }
    
    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }
    
    @Override
    public String toString() {
        return String.format("%s %s (%s)", firstName, lastName, email);
    }
}

/**
 * Account types available in the UK banking system
 */
enum AccountType {
    CURRENT("Current Account"),
    SAVINGS("Savings Account"),
    ISA("Individual Savings Account");
    
    private final String displayName;
    
    AccountType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}

/**
 * Account model representing a bank account
 * 
 * @author Michael Semera
 */
class Account {
    private final String accountNumber;
    private final String sortCode;
    private final String userId;
    private final AccountType accountType;
    private double balance;
    private final String currency;
    private final LocalDateTime createdDate;
    
    public Account(String accountNumber, String sortCode, String userId,
                  AccountType accountType, double balance, String currency) {
        this.accountNumber = accountNumber;
        this.sortCode = sortCode;
        this.userId = userId;
        this.accountType = accountType;
        this.balance = balance;
        this.currency = currency;
        this.createdDate = LocalDateTime.now();
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getSortCode() {
        return sortCode;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public AccountType getAccountType() {
        return accountType;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    public String getCurrency() {
        return currency;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    
    /**
     * Get formatted account details for display
     */
    public String getFormattedDetails() {
        return String.format("Sort Code: %s | Account: %s", sortCode, accountNumber);
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (£%.2f)", 
                           accountType.getDisplayName(), 
                           accountNumber, 
                           balance);
    }
}

/**
 * Transaction model representing a financial transaction
 * 
 * @author Michael Semera
 */
class Transaction {
    private final String transactionId;
    private final String accountNumber;
    private final String type;
    private final double amount;
    private final double balanceAfter;
    private final String description;
    private final LocalDateTime timestamp;
    
    public Transaction(String transactionId, String accountNumber, String type,
                      double amount, double balanceAfter, String description,
                      LocalDateTime timestamp) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.description = description;
        this.timestamp = timestamp;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getType() {
        return type;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public double getBalanceAfter() {
        return balanceAfter;
    }
    
    public String getDescription() {
        return description;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    /**
     * Get formatted date for display
     */
    public String getFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return timestamp.format(formatter);
    }
    
    /**
     * Get formatted amount with sign and currency
     */
    public String getFormattedAmount() {
        return String.format("%s£%.2f", 
                           amount >= 0 ? "+" : "", 
                           Math.abs(amount));
    }
    
    /**
     * Determine if transaction is credit or debit
     */
    public boolean isCredit() {
        return amount >= 0;
    }
    
    @Override
    public String toString() {
        return String.format("%s | %s | £%.2f | %s",
                           getFormattedDate(),
                           type,
                           amount,
                           description);
    }
}