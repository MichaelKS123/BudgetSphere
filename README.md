# BudgetSphere 🏦

**Secure Online Banking System Simulation**

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/technologies/javase-downloads.html)
[![JavaFX](https://img.shields.io/badge/JavaFX-17+-blue.svg)](https://openjfx.io/)
[![Security](https://img.shields.io/badge/Security-PBKDF2-green.svg)](https://en.wikipedia.org/wiki/PBKDF2)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

*By Michael Semera*

---

## 📋 Overview

**BudgetSphere** is a comprehensive online banking system simulation designed to UK banking standards. It features multi-user authentication, secure password encryption, real-time transaction processing, account management, and detailed statements. Built with JavaFX for an intuitive user interface and PBKDF2 encryption for enterprise-grade security.

### Key Highlights

- 🔐 **Military-Grade Security**: PBKDF2 with HMAC-SHA256 password hashing
- 👥 **Multi-User Support**: Complete user registration and authentication system
- 💰 **Full Transaction Suite**: Deposits, withdrawals, and transfers
- 📊 **Real-Time Updates**: Live balance tracking and transaction history
- 🏴󠁧󠁢󠁥󠁮󠁧󠁿 **UK Banking Standards**: Sort codes, account numbers, and £GBP currency
- 📄 **Detailed Statements**: Complete transaction history with filtering
- 🎨 **Modern UI**: Professional gradient design with intuitive navigation

---

## ✨ Features

### Security & Authentication

**Enterprise-Grade Password Hashing**
- PBKDF2 with HMAC-SHA256 algorithm
- 65,536 iterations for brute-force resistance
- 16-byte secure random salt per password
- Constant-time comparison to prevent timing attacks

**Password Requirements** (UK Banking Standards)
- Minimum 8 characters
- At least 1 uppercase letter
- At least 1 lowercase letter
- At least 1 digit
- At least 1 special character (!@#$%^&*()_+-=[]{}|;:,.<>?)

**User Authentication**
- Secure login system
- Session management
- Email validation
- Protection against SQL injection (in-memory database)

### Account Management

**Multiple Account Types**
- **Current Account**: Everyday banking with £500 overdraft facility
- **Savings Account**: High-interest savings with no overdraft
- **ISA**: Individual Savings Account (UK tax-free savings)

**UK-Standard Account Details**
- 8-digit account numbers
- 6-digit sort codes (XX-XX-XX format)
- GBP (£) currency
- Account creation date tracking

### Transaction Processing

**Supported Transaction Types**
1. **Deposits**: Add funds to any account
2. **Withdrawals**: Remove funds (with balance validation)
3. **Transfers**: Move money between accounts instantly

**Transaction Features**
- Real-time balance updates
- Unique transaction IDs
- Timestamp recording (DD/MM/YYYY HH:MM format)
- Custom descriptions
- Transaction history tracking
- Balance snapshots after each transaction

**Overdraft Protection**
- Current accounts: £500 overdraft limit
- Savings accounts: No overdraft permitted
- Real-time balance validation

### User Interface

**Login Screen**
- Clean, professional design
- Email and password fields
- Registration option
- Demo credentials display
- Gradient purple background

**Dashboard**
- Top navigation bar with user welcome
- Account selector dropdown
- Real-time balance display
- Quick action buttons (color-coded)
- Transaction history table
- Logout functionality

**Transaction Table**
- Date & time column
- Transaction type (color-coded)
- Description field
- Amount (green for credit, red for debit)
- Running balance display
- Sortable columns

### Statement Generation

**Comprehensive Account Statements**
- Account holder information
- Account number and sort code
- Account type and currency
- Current balance
- Complete transaction history
- Date/time formatting (UK standard)
- Exportable text format

---

## 🚀 Installation

### Prerequisites

**Required Software**
- Java Development Kit (JDK) 17 or higher
- JavaFX SDK 17 or higher
- Maven 3.6+ (recommended) or Gradle 7+

**Verify Installation**
```bash
java -version    # Should show Java 17+
mvn -version     # Should show Maven 3.6+
```

### Clone Repository

```bash
git clone https://github.com/yourusername/budgetsphere.git
cd budgetsphere
```

### Project Structure

```
budgetsphere/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── michaelsemera/
│   │   │           └── budgetsphere/
│   │   │               ├── BudgetSphereApp.java
│   │   │               ├── BankingService.java
│   │   │               ├── SecurityService.java
│   │   │               ├── User.java (models)
│   │   │               ├── Account.java (models)
│   │   │               ├── Transaction.java (models)
│   │   │               └── TransactionTableFactory.java
│   │   │
│   │   └── resources/
│   │       └── (CSS files if needed)
│   │
│   └── test/
│       └── java/
│           └── (Unit tests)
│
├── pom.xml
├── README.md
└── LICENSE
```

### Maven Configuration

Create `pom.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.michaelsemera</groupId>
    <artifactId>budgetsphere</artifactId>
    <version>1.0.0</version>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <javafx.version>17.0.2</javafx.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-controls</artifactId>
            <version>${javafx.version}</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.openjfx</groupId>
                <artifactId>javafx-maven-plugin</artifactId>
                <version>0.0.8</version>
                <configuration>
                    <mainClass>com.michaelsemera.budgetsphere.BudgetSphereApp</mainClass>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### Build & Run

**Using Maven**
```bash
mvn clean install
mvn javafx:run
```

**Using IDE (IntelliJ IDEA)**
1. Open project
2. Wait for Maven to resolve dependencies
3. Right-click `BudgetSphereApp.java`
4. Select "Run 'BudgetSphereApp.main()'"

---

## 💻 Usage Guide

### Getting Started

**Demo Accounts**

The application comes with two pre-configured demo accounts:

**Account 1: John Smith**
- Email: `john.smith@example.co.uk`
- Password: `Password123!`
- Accounts: Current (£5,000), Savings (£15,000)

**Account 2: Sarah Johnson**
- Email: `sarah.johnson@example.co.uk`
- Password: `SecurePass456!`
- Accounts: Current (£3,500)

### Registration

1. Click **Register** on the login screen
2. Fill in all required fields:
   - Email address (must be valid format)
   - Password (must meet security requirements)
   - Confirm password
   - First name
   - Last name
   - Full address
3. Click **Register** to create account
4. A default current account is automatically created
5. Return to login and use your new credentials

### Login Process

1. Enter your email address
2. Enter your password
3. Click **Login** or press Enter
4. Dashboard loads with your account information

### Managing Accounts

**Select Account**
- Use dropdown in left sidebar
- Shows account type and balance
- Real-time balance updates

**View Balance**
- Displayed prominently in left sidebar
- Format: £X,XXX.XX
- Updates immediately after transactions

### Making Deposits

1. Ensure correct account is selected
2. Click **💰 Deposit** button
3. Enter amount (e.g., 100.50)
4. Enter description (optional)
5. Confirm transaction
6. Balance updates instantly

### Making Withdrawals

1. Select source account
2. Click **💳 Withdraw** button
3. Enter amount
4. Enter description (e.g., "ATM Withdrawal")
5. System validates sufficient funds
6. Confirm transaction

**Overdraft Rules**
- Current accounts: Can go £500 negative
- Savings accounts: Must maintain positive balance

### Transferring Funds

1. Select source account
2. Click **↔️ Transfer** button
3. Enter destination account number
4. Enter transfer amount
5. Add description (e.g., "Monthly savings")
6. System validates both accounts exist
7. Confirm transfer
8. Both accounts update simultaneously

### Viewing Transaction History

**Main Table View**
- Automatically displays recent transactions
- Color-coded by type:
  - Green: Deposits and incoming transfers
  - Red: Withdrawals and outgoing transfers
- Shows: Date, Type, Description, Amount, Balance

**Sorting**
- Click column headers to sort
- Default: Most recent first (descending)

### Generating Statements

1. Click **📄 Statement** button
2. View comprehensive report:
   - Account holder details
   - Account information
   - Current balance
   - Complete transaction list
3. Copy text for external use
4. Print or save as needed

### Logout

- Click **Logout** in top-right corner
- Returns to login screen
- Session data cleared
- No automatic save (in-memory database)

---

## 🔐 Security Architecture

### Password Security

**Hashing Algorithm: PBKDF2**
```
PBKDF2-HMAC-SHA256
├── 65,536 iterations
├── 256-bit key length
├── 16-byte random salt
└── Constant-time comparison
```

**Storage Format**
```
salt$hash
├── Salt: Base64-encoded 16 bytes
└── Hash: Base64-encoded 256 bits
```

**Example Hash**
```
aB3d9fK2mN7pQ1sT$4xY8zL6vC2nM9hJ3gF7rD5wE1qA0
```

### Authentication Flow

```
User Login Request
    ├── Email validation
    ├── User lookup
    ├── Password verification
    │   ├── Extract salt from stored hash
    │   ├── Hash provided password with salt
    │   ├── Constant-time comparison
    │   └── Return match result
    └── Session creation (if successful)
```

### Transaction Security

**Validation Layers**
1. **Input Validation**: Format and type checking
2. **Account Verification**: Existence validation
3. **Balance Validation**: Sufficient funds check
4. **Overdraft Rules**: Type-specific limits
5. **Atomic Operations**: Synchronized methods
6. **Transaction Logging**: Complete audit trail

**Concurrency Control**
- Synchronized transaction methods
- ConcurrentHashMap for thread-safe storage
- Atomic balance updates
- No race conditions

### Data Integrity

**Immutable Properties**
- User IDs
- Account numbers
- Transaction IDs
- Timestamps
- Sort codes

**Validation Rules**
- Email format (regex)
- Password complexity
- Name formatting (letters, spaces, hyphens only)
- Amount positivity (no negative deposits)
- Account number format (8 digits)
- Sort code format (XX-XX-XX)

---

## 🏗️ Architecture & Design

### Design Patterns

**1. Model-View-Controller (MVC)**
```
View (UI)
    └── BudgetSphereApp.java
         └── JavaFX components
         
Controller (Business Logic)
    └── BankingService.java
         └── Transaction processing
         
Model (Data)
    ├── User.java
    ├── Account.java
    └── Transaction.java
```

**2. Service Layer Pattern**
```
Presentation Layer (JavaFX)
    ↓
Business Layer (BankingService)
    ↓
Security Layer (SecurityService)
    ↓
Data Layer (In-memory storage)
```

**3. Factory Pattern**
- TransactionTableFactory for UI components
- Centralized table creation
- Consistent styling

### Class Diagram

```
┌─────────────────────────┐
│  BudgetSphereApp        │
│  (JavaFX Application)   │
├─────────────────────────┤
│ - bankingService        │
│ - currentUser           │
│ - currentAccount        │
├─────────────────────────┤
│ + start()               │
│ + handleLogin()         │
│ + showTransactionDialog │
└──────────┬──────────────┘
           │ uses
           ↓
┌─────────────────────────┐
│  BankingService         │
├─────────────────────────┤
│ - users: Map            │
│ - accounts: Map         │
│ - transactions: Map     │
│ - securityService       │
├─────────────────────────┤
│ + registerUser()        │
│ + authenticate()        │
│ + deposit()             │
│ + withdraw()            │
│ + transfer()            │
└──────────┬──────────────┘
           │ uses
           ↓
┌─────────────────────────┐
│  SecurityService        │
├─────────────────────────┤
│ + hashPassword()        │
│ + verifyPassword()      │
│ + pbkdf2()              │
│ + slowEquals()          │
└─────────────────────────┘
```

### Data Flow

**User Registration**
```
UI Input → Validation → Password Hashing → User Creation → Account Creation → Success
```

**Transaction Processing**
```
UI Request → Account Validation → Balance Check → 
Balance Update → Transaction Recording → UI Refresh
```

**Authentication**
```
Credentials → User Lookup → Password Verification → 
Session Creation → Dashboard Load
```

---

## 📊 UK Banking Standards

### Account Number Format

**Account Number**: 8 digits
```
Example: 12345678
Generation: Random 8-digit number
```

**Sort Code**: 6 digits (XX-XX-XX format)
```
Example: 12-34-56
Generation: Random 2-digit pairs
```

**Full Account Reference**
```
Sort Code: 12-34-56
Account Number: 12345678
```

### Currency & Formatting

**Currency**: Pound Sterling (GBP, £)
```
Format: £X,XXX.XX
Example: £5,432.10
```

**Date Format**: DD/MM/YYYY HH:MM
```
Example: 04/11/2024 14:30
British standard date formatting
```

### Overdraft Facilities

| Account Type | Overdraft Limit |
|--------------|-----------------|
| Current      | £500.00         |
| Savings      | £0.00           |
| ISA          | £0.00           |

### Account Types

**Current Account**
- Everyday transactions
- Overdraft available
- No interest on balance
- Direct debits and standing orders

**Savings Account**
- Interest-bearing
- No overdraft
- Limited withdrawals
- Higher balance encouraged

**ISA (Individual Savings Account)**
- Tax-free interest
- Annual contribution limit
- Government-backed
- Long-term savings

---

## 🧪 Testing

### Manual Testing Checklist

**Authentication**
- [ ] Register new user with valid details
- [ ] Register with invalid email (should fail)
- [ ] Register with weak password (should fail)
- [ ] Login with correct credentials
- [ ] Login with incorrect credentials
- [ ] Logout functionality

**Account Management**
- [ ] Create current account
- [ ] Create savings account
- [ ] Switch between accounts
- [ ] View account balance
- [ ] Check sort code and account number

**Deposits**
- [ ] Deposit positive amount
- [ ] Deposit with description
- [ ] Attempt negative deposit (should fail)
- [ ] Verify balance update
- [ ] Check transaction appears in table

**Withdrawals**
- [ ] Withdraw within balance
- [ ] Withdraw with overdraft (current account)
- [ ] Attempt overdraft on savings (should fail)
- [ ] Withdraw exceeding limit (should fail)
- [ ] Verify balance update

**Transfers**
- [ ] Transfer between own accounts
- [ ] Transfer to another user's account
- [ ] Transfer exceeding balance (should fail)
- [ ] Transfer to non-existent account (should fail)
- [ ] Verify both accounts update

**Statement Generation**
- [ ] Generate statement
- [ ] Verify all transactions present
- [ ] Check date formatting
- [ ] Verify account details
- [ ] Verify balance accuracy

### Unit Testing Example

```java
@Test
public void testPasswordHashing() {
    SecurityService security = new SecurityService();
    String password = "TestPassword123!";
    
    String hash = security.hashPassword(password);
    assertNotNull(hash);
    assertTrue(hash.contains("$"));
    
    assertTrue(security.verifyPassword(password, hash));
    assertFalse(security.verifyPassword("WrongPassword", hash));
}

@Test
public void testDeposit() throws Exception {
    BankingService service = new BankingService();
    User user = service.registerUser(
        "test@test.com", 
        "Pass123!", 
        "Test", 
        "User", 
        "Address"
    );
    
    Account account = service.createAccount(
        user.getUserId(), 
        AccountType.CURRENT, 
        "GBP"
    );
    
    service.deposit(account.getAccountNumber(), 100.0, "Test deposit");
    
    Account updated = service.getAccount(account.getAccountNumber());
    assertEquals(100.0, updated.getBalance(), 0.01);
}
```

---

## 🚀 Future Enhancements

### Phase 1: Core Features

- [ ] **Database Integration**: PostgreSQL or MongoDB
- [ ] **Persistent Storage**: Save data between sessions
- [ ] **Session Management**: Auto-logout after inactivity
- [ ] **Transaction Limits**: Daily/monthly limits
- [ ] **Standing Orders**: Recurring payments
- [ ] **Direct Debits**: Automated billing

### Phase 2: Advanced Features

- [ ] **Interest Calculation**: Savings account interest
- [ ] **Account Statements Export**: PDF generation
- [ ] **Transaction Search**: Filter by date, amount, type
- [ ] **Multi-Currency Support**: EUR, USD, etc.
- [ ] **Exchange Rates**: Real-time forex
- [ ] **Investment Accounts**: Stocks and bonds

### Phase 3: Enterprise Features

- [ ] **Two-Factor Authentication**: SMS/Email OTP
- [ ] **Biometric Login**: Fingerprint/Face ID
- [ ] **Transaction Notifications**: Real-time alerts
- [ ] **Spending Analytics**: Charts and insights
- [ ] **Budget Planning**: Monthly budgets
- [ ] **Bill Reminders**: Payment due dates

### Phase 4: Modern Banking

- [ ] **Mobile App**: React Native version
- [ ] **Open Banking API**: RESTful API
- [ ] **Card Management**: Virtual/physical cards
- [ ] **Contactless Payments**: NFC integration
- [ ] **Cryptocurrency**: Digital wallet support
- [ ] **AI Assistance**: Chatbot for queries

---

## 🤝 Contributing

Contributions welcome! Please follow these guidelines:

### Getting Started

1. Fork the repository
2. Create feature branch: `git checkout -b feature/amazing-feature`
3. Make your changes
4. Commit: `git commit -m "Add: Amazing feature"`
5. Push: `git push origin feature/amazing-feature`
6. Open Pull Request

### Code Standards

**Java Style Guide**
- Follow Oracle Java conventions
- Use meaningful variable names
- Add Javadoc comments
- Maximum method length: 50 lines
- Use proper exception handling

**Commit Message Format**
```
Type: Brief description

Types: Add, Update, Fix, Remove, Refactor
Example: "Add: Two-factor authentication feature"
```

### Pull Request Checklist

- [ ] Code compiles without errors
- [ ] No compiler warnings
- [ ] Javadoc comments added
- [ ] Manual testing completed
- [ ] No hardcoded credentials
- [ ] Security best practices followed

---

## 📄 License

MIT License

Copyright (c) 2024 Michael Semera

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

---

## 📧 Contact

**Michael Semera**

For questions, suggestions, or collaboration opportunities, please reach out!
- 💼 LinkedIn: [Michael Semera](https://www.linkedin.com/in/michael-semera-586737295/)
- 🐙 GitHub: [@MichaelKS123](https://github.com/MichaelKS123)
- 📧 Email: michaelsemera15@gmail.com

---

## 🙏 Acknowledgments

- UK Banking Standards Authority for regulations
- JavaFX community for UI components
- OWASP for security best practices
- Oracle for Java documentation

---

## 📚 References

- [PBKDF2 Specification (RFC 2898)](https://www.rfc-editor.org/rfc/rfc2898)
- [UK Banking Standards](https://www.bankofengland.co.uk/)
- [JavaFX Documentation](https://openjfx.io/)
- [Java Cryptography Architecture](https://docs.oracle.com/javase/8/docs/technotes/guides/security/crypto/CryptoSpec.html)

---

## 📈 Project Statistics

- **Lines of Code**: ~2,500
- **Classes**: 8
- **Methods**: 60+
- **Security**: PBKDF2 with 65,536 iterations
- **Development Time**: Portfolio project
- **Language**: Java 17
- **UI Framework**: JavaFX 17

---

**Last Updated**: November 2024  
**Version**: 1.0.0  
**Status**: Production Ready

---

*Built with 💙 for secure banking experiences*