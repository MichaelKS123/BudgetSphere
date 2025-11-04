package com.michaelsemera.budgetsphere;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * BudgetSphere - Secure Online Banking System Simulation
 * 
 * @author Michael Semera
 * @version 1.0
 * 
 * A comprehensive JavaFX banking application with multi-user support,
 * secure authentication, transaction management, and account statements.
 * Designed for UK banking standards.
 */
public class BudgetSphereApp extends Application {
    
    private BankingService bankingService;
    private Stage primaryStage;
    private User currentUser;
    private Account currentAccount;
    
    // Scenes
    private Scene loginScene;
    private Scene dashboardScene;
    
    // UI Components
    private Label dashboardWelcomeLabel;
    private Label balanceLabel;
    private TableView<Transaction> transactionTable;
    private ComboBox<Account> accountSelector;
    
    private static final String APP_TITLE = "BudgetSphere - Online Banking";
    private static final int WINDOW_WIDTH = 1000;
    private static final int WINDOW_HEIGHT = 700;
    
    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.bankingService = new BankingService();
        
        // Initialize demo accounts
        initializeDemoData();
        
        // Create scenes
        loginScene = createLoginScene();
        
        primaryStage.setTitle(APP_TITLE);
        primaryStage.setScene(loginScene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    /**
     * Initialize demonstration data with sample users and accounts
     */
    private void initializeDemoData() {
        try {
            // Demo User 1: John Smith
            User john = bankingService.registerUser(
                "john.smith@example.co.uk",
                "Password123!",
                "John",
                "Smith",
                "123 High Street, London, SW1A 1AA"
            );
            
            Account johnCurrent = bankingService.createAccount(
                john.getUserId(),
                AccountType.CURRENT,
                "GBP"
            );
            bankingService.deposit(johnCurrent.getAccountNumber(), 5000.00, "Initial deposit");
            
            Account johnSavings = bankingService.createAccount(
                john.getUserId(),
                AccountType.SAVINGS,
                "GBP"
            );
            bankingService.deposit(johnSavings.getAccountNumber(), 15000.00, "Savings deposit");
            
            // Demo User 2: Sarah Johnson
            User sarah = bankingService.registerUser(
                "sarah.johnson@example.co.uk",
                "SecurePass456!",
                "Sarah",
                "Johnson",
                "456 King's Road, Manchester, M1 1AA"
            );
            
            Account sarahCurrent = bankingService.createAccount(
                sarah.getUserId(),
                AccountType.CURRENT,
                "GBP"
            );
            bankingService.deposit(sarahCurrent.getAccountNumber(), 3500.00, "Initial deposit");
            
            // Create some transactions
            bankingService.withdraw(johnCurrent.getAccountNumber(), 150.00, "Tesco Supermarket");
            bankingService.withdraw(johnCurrent.getAccountNumber(), 45.50, "Costa Coffee");
            bankingService.transfer(
                johnCurrent.getAccountNumber(),
                johnSavings.getAccountNumber(),
                500.00,
                "Monthly savings"
            );
            
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Initialization Error", e.getMessage());
        }
    }
    
    /**
     * Creates the login scene
     */
    private Scene createLoginScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #667eea 0%, #764ba2 100%);");
        
        // Center content
        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(40));
        centerBox.setMaxWidth(450);
        centerBox.setStyle("-fx-background-color: white; -fx-background-radius: 15px; " +
                          "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 5);");
        
        // Logo and title
        Label logoLabel = new Label("🏦 BudgetSphere");
        logoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        logoLabel.setStyle("-fx-text-fill: #667eea;");
        
        Label subtitleLabel = new Label("Secure Online Banking");
        subtitleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        subtitleLabel.setStyle("-fx-text-fill: #666666;");
        
        Separator separator = new Separator();
        separator.setPadding(new Insets(10, 0, 10, 0));
        
        // Login form
        GridPane loginForm = new GridPane();
        loginForm.setHgap(10);
        loginForm.setVgap(15);
        loginForm.setAlignment(Pos.CENTER);
        
        Label emailLabel = new Label("Email:");
        emailLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setPrefWidth(300);
        emailField.setStyle("-fx-font-size: 13px; -fx-padding: 10px;");
        
        Label passwordLabel = new Label("Password:");
        passwordLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setPrefWidth(300);
        passwordField.setStyle("-fx-font-size: 13px; -fx-padding: 10px;");
        
        loginForm.add(emailLabel, 0, 0);
        loginForm.add(emailField, 0, 1);
        loginForm.add(passwordLabel, 0, 2);
        loginForm.add(passwordField, 0, 3);
        
        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(140);
        loginButton.setStyle("-fx-background-color: #667eea; -fx-text-fill: white; " +
                            "-fx-font-size: 14px; -fx-padding: 12px; -fx-font-weight: bold;");
        
        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(140);
        registerButton.setStyle("-fx-background-color: #764ba2; -fx-text-fill: white; " +
                               "-fx-font-size: 14px; -fx-padding: 12px; -fx-font-weight: bold;");
        
        buttonBox.getChildren().addAll(loginButton, registerButton);
        
        // Demo credentials info
        Label demoLabel = new Label("Demo Accounts:");
        demoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        demoLabel.setStyle("-fx-text-fill: #666666;");
        
        Label demo1Label = new Label("john.smith@example.co.uk / Password123!");
        demo1Label.setFont(Font.font("Arial", FontWeight.NORMAL, 11));
        demo1Label.setStyle("-fx-text-fill: #888888;");
        
        Label demo2Label = new Label("sarah.johnson@example.co.uk / SecurePass456!");
        demo2Label.setFont(Font.font("Arial", FontWeight.NORMAL, 11));
        demo2Label.setStyle("-fx-text-fill: #888888;");
        
        centerBox.getChildren().addAll(
            logoLabel, subtitleLabel, separator, loginForm, buttonBox,
            new Separator(), demoLabel, demo1Label, demo2Label
        );
        
        // Event handlers
        loginButton.setOnAction(e -> handleLogin(emailField.getText(), passwordField.getText()));
        registerButton.setOnAction(e -> showRegistrationDialog());
        
        passwordField.setOnAction(e -> handleLogin(emailField.getText(), passwordField.getText()));
        
        // Center the box
        StackPane container = new StackPane(centerBox);
        container.setAlignment(Pos.CENTER);
        root.setCenter(container);
        
        return new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
    }
    
    /**
     * Creates the dashboard scene
     */
    private Scene createDashboardScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f7fa;");
        
        // Top bar
        HBox topBar = createTopBar();
        root.setTop(topBar);
        
        // Left sidebar
        VBox sidebar = createSidebar();
        root.setLeft(sidebar);
        
        // Center content
        VBox centerContent = createCenterContent();
        root.setCenter(centerContent);
        
        return new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
    }
    
    /**
     * Creates the top navigation bar
     */
    private HBox createTopBar() {
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(15, 20, 15, 20));
        topBar.setStyle("-fx-background-color: #667eea;");
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setSpacing(20);
        
        Label logoLabel = new Label("🏦 BudgetSphere");
        logoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        logoLabel.setStyle("-fx-text-fill: white;");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        dashboardWelcomeLabel = new Label();
        dashboardWelcomeLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        dashboardWelcomeLabel.setStyle("-fx-text-fill: white;");
        
        Button logoutButton = new Button("Logout");
        logoutButton.setStyle("-fx-background-color: white; -fx-text-fill: #667eea; " +
                             "-fx-font-weight: bold; -fx-padding: 8px 20px;");
        logoutButton.setOnAction(e -> handleLogout());
        
        topBar.getChildren().addAll(logoLabel, spacer, dashboardWelcomeLabel, logoutButton);
        return topBar;
    }
    
    /**
     * Creates the sidebar with account selector
     */
    private VBox createSidebar() {
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(250);
        sidebar.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-width: 0 1 0 0;");
        
        Label accountLabel = new Label("Select Account");
        accountLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        accountSelector = new ComboBox<>();
        accountSelector.setPrefWidth(210);
        accountSelector.setPromptText("Choose account...");
        accountSelector.setOnAction(e -> handleAccountChange());
        
        Separator separator = new Separator();
        
        balanceLabel = new Label("Balance: £0.00");
        balanceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        balanceLabel.setStyle("-fx-text-fill: #667eea;");
        balanceLabel.setWrapText(true);
        
        VBox quickActions = createQuickActionsPanel();
        
        sidebar.getChildren().addAll(
            accountLabel, accountSelector, separator, balanceLabel,
            new Separator(), quickActions
        );
        
        return sidebar;
    }
    
    /**
     * Creates quick action buttons panel
     */
    private VBox createQuickActionsPanel() {
        VBox actionsBox = new VBox(10);
        
        Label actionsLabel = new Label("Quick Actions");
        actionsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        Button depositBtn = createActionButton("💰 Deposit", "#4CAF50");
        depositBtn.setOnAction(e -> showTransactionDialog(TransactionType.DEPOSIT));
        
        Button withdrawBtn = createActionButton("💳 Withdraw", "#f44336");
        withdrawBtn.setOnAction(e -> showTransactionDialog(TransactionType.WITHDRAWAL));
        
        Button transferBtn = createActionButton("↔️ Transfer", "#2196F3");
        transferBtn.setOnAction(e -> showTransferDialog());
        
        Button statementBtn = createActionButton("📄 Statement", "#FF9800");
        statementBtn.setOnAction(e -> showStatementDialog());
        
        actionsBox.getChildren().addAll(actionsLabel, depositBtn, withdrawBtn, transferBtn, statementBtn);
        return actionsBox;
    }
    
    /**
     * Creates styled action button
     */
    private Button createActionButton(String text, String color) {
        Button button = new Button(text);
        button.setPrefWidth(210);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                       "-fx-font-size: 13px; -fx-padding: 12px; -fx-font-weight: bold;");
        return button;
    }
    
    /**
     * Creates the center content area with transactions
     */
    private VBox createCenterContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        Label transactionsLabel = new Label("Recent Transactions");
        transactionsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        transactionTable = TransactionTableFactory.createTransactionTable();
        
        content.getChildren().addAll(transactionsLabel, transactionTable);
        return content;
    }
    
    /**
     * Handles user login
     */
    private void handleLogin(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Login Failed", "Please enter email and password.");
            return;
        }
        
        try {
            currentUser = bankingService.authenticate(email, password);
            
            if (currentUser != null) {
                dashboardScene = createDashboardScene();
                loadUserAccounts();
                primaryStage.setScene(dashboardScene);
                
                dashboardWelcomeLabel.setText("Welcome, " + currentUser.getFirstName() + " " + currentUser.getLastName());
            } else {
                showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid email or password.");
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Login Error", e.getMessage());
        }
    }
    
    /**
     * Handles user logout
     */
    private void handleLogout() {
        currentUser = null;
        currentAccount = null;
        primaryStage.setScene(loginScene);
    }
    
    /**
     * Loads user accounts into the selector
     */
    private void loadUserAccounts() {
        var accounts = bankingService.getUserAccounts(currentUser.getUserId());
        accountSelector.getItems().clear();
        accountSelector.getItems().addAll(accounts);
        
        if (!accounts.isEmpty()) {
            accountSelector.getSelectionModel().selectFirst();
            handleAccountChange();
        }
    }
    
    /**
     * Handles account selection change
     */
    private void handleAccountChange() {
        currentAccount = accountSelector.getValue();
        if (currentAccount != null) {
            updateAccountDisplay();
        }
    }
    
    /**
     * Updates the account balance and transactions display
     */
    private void updateAccountDisplay() {
        if (currentAccount != null) {
            balanceLabel.setText(String.format("Balance: £%.2f", currentAccount.getBalance()));
            
            var transactions = bankingService.getAccountTransactions(currentAccount.getAccountNumber());
            transactionTable.getItems().clear();
            transactionTable.getItems().addAll(transactions);
        }
    }
    
    /**
     * Shows registration dialog
     */
    private void showRegistrationDialog() {
        Dialog<User> dialog = new Dialog<>();
        dialog.setTitle("Register New Account");
        dialog.setHeaderText("Create your BudgetSphere account");
        
        ButtonType registerButtonType = new ButtonType("Register", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(registerButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");
        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name");
        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");
        TextArea addressField = new TextArea();
        addressField.setPromptText("Address");
        addressField.setPrefRowCount(3);
        
        grid.add(new Label("Email:"), 0, 0);
        grid.add(emailField, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(passwordField, 1, 1);
        grid.add(new Label("Confirm:"), 0, 2);
        grid.add(confirmPasswordField, 1, 2);
        grid.add(new Label("First Name:"), 0, 3);
        grid.add(firstNameField, 1, 3);
        grid.add(new Label("Last Name:"), 0, 4);
        grid.add(lastNameField, 1, 4);
        grid.add(new Label("Address:"), 0, 5);
        grid.add(addressField, 1, 5);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == registerButtonType) {
                if (!passwordField.getText().equals(confirmPasswordField.getText())) {
                    showAlert(Alert.AlertType.ERROR, "Registration Failed", "Passwords do not match.");
                    return null;
                }
                
                try {
                    User newUser = bankingService.registerUser(
                        emailField.getText(),
                        passwordField.getText(),
                        firstNameField.getText(),
                        lastNameField.getText(),
                        addressField.getText()
                    );
                    
                    // Create default current account
                    bankingService.createAccount(newUser.getUserId(), AccountType.CURRENT, "GBP");
                    
                    showAlert(Alert.AlertType.INFORMATION, "Success", 
                             "Account registered successfully! You can now login.");
                    return newUser;
                } catch (Exception e) {
                    showAlert(Alert.AlertType.ERROR, "Registration Failed", e.getMessage());
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait();
    }
    
    /**
     * Shows transaction dialog (deposit/withdraw)
     */
    private void showTransactionDialog(TransactionType type) {
        if (currentAccount == null) {
            showAlert(Alert.AlertType.WARNING, "No Account", "Please select an account first.");
            return;
        }
        
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(type == TransactionType.DEPOSIT ? "Deposit Funds" : "Withdraw Funds");
        dialog.setHeaderText("Enter amount and description");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField amountField = new TextField();
        amountField.setPromptText("0.00");
        TextField descField = new TextField();
        descField.setPromptText("Description");
        
        grid.add(new Label("Amount (£):"), 0, 0);
        grid.add(amountField, 1, 0);
        grid.add(new Label("Description:"), 0, 1);
        grid.add(descField, 1, 1);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.showAndWait().ifPresent(result -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String description = descField.getText().isEmpty() ? 
                    (type == TransactionType.DEPOSIT ? "Deposit" : "Withdrawal") : 
                    descField.getText();
                
                if (type == TransactionType.DEPOSIT) {
                    bankingService.deposit(currentAccount.getAccountNumber(), amount, description);
                } else {
                    bankingService.withdraw(currentAccount.getAccountNumber(), amount, description);
                }
                
                currentAccount = bankingService.getAccount(currentAccount.getAccountNumber());
                updateAccountDisplay();
                
                showAlert(Alert.AlertType.INFORMATION, "Success", 
                         String.format("Transaction completed: £%.2f", amount));
            } catch (NumberFormatException e) {
                showAlert(Alert.AlertType.ERROR, "Invalid Amount", "Please enter a valid number.");
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Transaction Failed", e.getMessage());
            }
        });
    }
    
    /**
     * Shows transfer dialog
     */
    private void showTransferDialog() {
        if (currentAccount == null) {
            showAlert(Alert.AlertType.WARNING, "No Account", "Please select an account first.");
            return;
        }
        
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Transfer Funds");
        dialog.setHeaderText("Transfer between accounts");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField toAccountField = new TextField();
        toAccountField.setPromptText("Destination Account Number");
        TextField amountField = new TextField();
        amountField.setPromptText("0.00");
        TextField descField = new TextField();
        descField.setPromptText("Description");
        
        grid.add(new Label("To Account:"), 0, 0);
        grid.add(toAccountField, 1, 0);
        grid.add(new Label("Amount (£):"), 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(new Label("Description:"), 0, 2);
        grid.add(descField, 1, 2);
        
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        dialog.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    String toAccount = toAccountField.getText();
                    double amount = Double.parseDouble(amountField.getText());
                    String description = descField.getText().isEmpty() ? "Transfer" : descField.getText();
                    
                    bankingService.transfer(
                        currentAccount.getAccountNumber(),
                        toAccount,
                        amount,
                        description
                    );
                    
                    currentAccount = bankingService.getAccount(currentAccount.getAccountNumber());
                    updateAccountDisplay();
                    
                    showAlert(Alert.AlertType.INFORMATION, "Success", 
                             String.format("Transfer completed: £%.2f to %s", amount, toAccount));
                } catch (NumberFormatException e) {
                    showAlert(Alert.AlertType.ERROR, "Invalid Amount", "Please enter a valid number.");
                } catch (Exception e) {
                    showAlert(Alert.AlertType.ERROR, "Transfer Failed", e.getMessage());
                }
            }
        });
    }
    
    /**
     * Shows account statement dialog
     */
    private void showStatementDialog() {
        if (currentAccount == null) {
            showAlert(Alert.AlertType.WARNING, "No Account", "Please select an account first.");
            return;
        }
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Account Statement");
        alert.setHeaderText(String.format("Statement for Account: %s", currentAccount.getAccountNumber()));
        
        StringBuilder statement = new StringBuilder();
        statement.append(String.format("Account Holder: %s %s\n", 
                        currentUser.getFirstName(), currentUser.getLastName()));
        statement.append(String.format("Account Type: %s\n", currentAccount.getAccountType()));
        statement.append(String.format("Currency: %s\n", currentAccount.getCurrency()));
        statement.append(String.format("Current Balance: £%.2f\n\n", currentAccount.getBalance()));
        statement.append("Recent Transactions:\n");
        statement.append("-".repeat(50) + "\n");
        
        var transactions = bankingService.getAccountTransactions(currentAccount.getAccountNumber());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        for (Transaction t : transactions) {
            statement.append(String.format("%s | %s | £%.2f | %s\n",
                t.getTimestamp().format(formatter),
                t.getType(),
                t.getAmount(),
                t.getDescription()
            ));
        }
        
        TextArea textArea = new TextArea(statement.toString());
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setPrefSize(600, 400);
        
        alert.getDialogPane().setContent(textArea);
        alert.showAndWait();
    }
    
    /**
     * Shows alert dialog
     */
    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}

/**
 * Transaction type enumeration
 */
enum TransactionType {
    DEPOSIT, WITHDRAWAL, TRANSFER
}