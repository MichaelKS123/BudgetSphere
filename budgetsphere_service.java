package com.michaelsemera.budgetsphere;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Core banking service handling all business logic
 * 
 * @author Michael Semera
 */
public class BankingService {
    
    private final Map<String, User> users;
    private final Map<String, Account> accounts;
    private final Map<String, List<Transaction>> transactions;
    private final SecurityService securityService;
    
    private static final double MIN_BALANCE = 0.00;
    private static final double OVERDRAFT_LIMIT = 500.00; // UK standard overdraft
    
    public BankingService() {
        this.users = new ConcurrentHashMap<>();
        this.accounts = new ConcurrentHashMap<>();
        this.transactions = new ConcurrentHashMap<>();
        this.securityService = new SecurityService();
    }
    
    /**
     * Register a new user
     * 
     * @param email User's email address
     * @param password User's password (will be hashed)
     * @param firstName User's first name
     * @param lastName User's last name
     * @param address User's address
     * @return Created User object
     * @throws IllegalArgumentException if validation fails
     */
    public User registerUser(String email, String password, String firstName, 
                            String lastName, String address) {
        // Validate input
        validateEmail(email);
        validatePassword(password);
        validateName(firstName, "First name");
        validateName(lastName, "Last name");
        
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty");
        }
        
        // Check if user already exists
        if (users.values().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(email))) {
            throw new IllegalArgumentException("User with this email already exists");
        }
        
        // Hash password
        String hashedPassword = securityService.hashPassword(password);
        
        // Create user
        String userId = generateUserId();
        User user = new User(userId, email, hashedPassword, firstName, lastName, address);
        
        users.put(userId, user);
        return user;
    }
    
    /**
     * Authenticate user with email and password
     * 
     * @param email User's email
     * @param password User's password
     * @return Authenticated User object or null if authentication fails
     */
    public User authenticate(String email, String password) {
        User user = users.values().stream()
            .filter(u -> u.getEmail().equalsIgnoreCase(email))
            .findFirst()
            .orElse(null);
        
        if (user != null && securityService.verifyPassword(password, user.getPasswordHash())) {
            user.setLastLogin(LocalDateTime.now());
            return user;
        }
        
        return null;
    }
    
    /**
     * Create a new account for a user
     * 
     * @param userId User ID
     * @param accountType Type of account
     * @param currency Currency code
     * @return Created Account object
     */
    public Account createAccount(String userId, AccountType accountType, String currency) {
        if (!users.containsKey(userId)) {
            throw new IllegalArgumentException("User not found");
        }
        
        String accountNumber = generateAccountNumber();
        String sortCode = generateSortCode();
        
        Account account = new Account(
            accountNumber,
            sortCode,
            userId,
            accountType,
            0.0,
            currency
        );
        
        accounts.put(accountNumber, account);
        transactions.put(accountNumber, new ArrayList<>());
        
        return account;
    }
    
    /**
     * Get all accounts for a user
     * 
     * @param userId User ID
     * @return List of user's accounts
     */
    public List<Account> getUserAccounts(String userId) {
        return accounts.values().stream()
            .filter(a -> a.getUserId().equals(userId))
            .collect(Collectors.toList());
    }
    
    /**
     * Get account by account number
     * 
     * @param accountNumber Account number
     * @return Account object or null
     */
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    
    /**
     * Deposit funds into an account
     * 
     * @param accountNumber Account number
     * @param amount Amount to deposit
     * @param description Transaction description
     * @throws IllegalArgumentException if validation fails
     */
    public synchronized void deposit(String accountNumber, double amount, String description) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        
        // Update balance
        account.setBalance(account.getBalance() + amount);
        
        // Record transaction
        Transaction transaction = new Transaction(
            generateTransactionId(),
            accountNumber,
            "DEPOSIT",
            amount,
            account.getBalance(),
            description,
            LocalDateTime.now()
        );
        
        transactions.get(accountNumber).add(transaction);
    }
    
    /**
     * Withdraw funds from an account
     * 
     * @param accountNumber Account number
     * @param amount Amount to withdraw
     * @param description Transaction description
     * @throws IllegalArgumentException if validation fails
     */
    public synchronized void withdraw(String accountNumber, double amount, String description) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        
        // Check if sufficient funds (including overdraft for current accounts)
        double availableBalance = account.getBalance();
        if (account.getAccountType() == AccountType.CURRENT) {
            availableBalance += OVERDRAFT_LIMIT;
        }
        
        if (amount > availableBalance) {
            throw new IllegalArgumentException(
                String.format("Insufficient funds. Available: £%.2f", availableBalance)
            );
        }
        
        // Update balance
        account.setBalance(account.getBalance() - amount);
        
        // Record transaction
        Transaction transaction = new Transaction(
            generateTransactionId(),
            accountNumber,
            "WITHDRAWAL",
            -amount,
            account.getBalance(),
            description,
            LocalDateTime.now()
        );
        
        transactions.get(accountNumber).add(transaction);
    }
    
    /**
     * Transfer funds between accounts
     * 
     * @param fromAccountNumber Source account
     * @param toAccountNumber Destination account
     * @param amount Amount to transfer
     * @param description Transaction description
     * @throws IllegalArgumentException if validation fails
     */
    public synchronized void transfer(String fromAccountNumber, String toAccountNumber,
                                     double amount, String description) {
        Account fromAccount = accounts.get(fromAccountNumber);
        Account toAccount = accounts.get(toAccountNumber);
        
        if (fromAccount == null) {
            throw new IllegalArgumentException("Source account not found");
        }
        
        if (toAccount == null) {
            throw new IllegalArgumentException("Destination account not found");
        }
        
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        
        // Check available balance
        double availableBalance = fromAccount.getBalance();
        if (fromAccount.getAccountType() == AccountType.CURRENT) {
            availableBalance += OVERDRAFT_LIMIT;
        }
        
        if (amount > availableBalance) {
            throw new IllegalArgumentException(
                String.format("Insufficient funds. Available: £%.2f", availableBalance)
            );
        }
        
        // Perform transfer
        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);
        
        // Record transactions
        String transactionId = generateTransactionId();
        
        Transaction debitTransaction = new Transaction(
            transactionId,
            fromAccountNumber,
            "TRANSFER_OUT",
            -amount,
            fromAccount.getBalance(),
            description + " to " + toAccountNumber,
            LocalDateTime.now()
        );
        
        Transaction creditTransaction = new Transaction(
            transactionId,
            toAccountNumber,
            "TRANSFER_IN",
            amount,
            toAccount.getBalance(),
            description + " from " + fromAccountNumber,
            LocalDateTime.now()
        );
        
        transactions.get(fromAccountNumber).add(debitTransaction);
        transactions.get(toAccountNumber).add(creditTransaction);
    }
    
    /**
     * Get all transactions for an account
     * 
     * @param accountNumber Account number
     * @return List of transactions (most recent first)
     */
    public List<Transaction> getAccountTransactions(String accountNumber) {
        List<Transaction> accountTransactions = transactions.get(accountNumber);
        if (accountTransactions == null) {
            return new ArrayList<>();
        }
        
        // Return copy sorted by timestamp descending
        return accountTransactions.stream()
            .sorted((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()))
            .collect(Collectors.toList());
    }
    
    /**
     * Get transactions within a date range
     * 
     * @param accountNumber Account number
     * @param startDate Start date
     * @param endDate End date
     * @return Filtered list of transactions
     */
    public List<Transaction> getTransactionsByDateRange(String accountNumber,
                                                       LocalDateTime startDate,
                                                       LocalDateTime endDate) {
        return getAccountTransactions(accountNumber).stream()
            .filter(t -> !t.getTimestamp().isBefore(startDate) && 
                        !t.getTimestamp().isAfter(endDate))
            .collect(Collectors.toList());
    }
    
    // ============= Validation Methods =============
    
    private void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        // Basic email validation (UK-focused)
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }
    
    private void validatePassword(String password) {
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }
        
        // UK banking password requirements
        boolean hasUppercase = password.chars().anyMatch(Character::isUpperCase);
        boolean hasLowercase = password.chars().anyMatch(Character::isLowerCase);
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        boolean hasSpecial = password.chars()
            .anyMatch(c -> "!@#$%^&*()_+-=[]{}|;:,.<>?".indexOf(c) >= 0);
        
        if (!hasUppercase || !hasLowercase || !hasDigit || !hasSpecial) {
            throw new IllegalArgumentException(
                "Password must contain uppercase, lowercase, digit, and special character"
            );
        }
    }
    
    private void validateName(String name, String fieldName) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        
        if (name.length() < 2) {
            throw new IllegalArgumentException(fieldName + " must be at least 2 characters");
        }
        
        if (!name.matches("^[A-Za-z\\s'-]+$")) {
            throw new IllegalArgumentException(fieldName + " contains invalid characters");
        }
    }
    
    // ============= ID Generation Methods =============
    
    private String generateUserId() {
        return "USR" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    private String generateAccountNumber() {
        // UK account number format (8 digits)
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
    
    private String generateSortCode() {
        // UK sort code format (XX-XX-XX)
        Random random = new Random();
        return String.format("%02d-%02d-%02d",
            random.nextInt(100),
            random.nextInt(100),
            random.nextInt(100)
        );
    }
    
    private String generateTransactionId() {
        return "TXN" + System.currentTimeMillis() + 
               UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}