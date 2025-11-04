package com.michaelsemera.budgetsphere;

import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Factory class for creating styled transaction tables
 * 
 * @author Michael Semera
 */
public class TransactionTableFactory {
    
    /**
     * Creates a styled TableView for transactions
     * 
     * @return Configured TableView
     */
    public static TableView<Transaction> createTransactionTable() {
        TableView<Transaction> table = new TableView<>();
        table.setStyle("-fx-background-color: white;");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        // Date column
        TableColumn<Transaction, String> dateColumn = new TableColumn<>("Date & Time");
        dateColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getFormattedDate()
            )
        );
        dateColumn.setPrefWidth(150);
        
        // Type column
        TableColumn<Transaction, String> typeColumn = new TableColumn<>("Type");
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeColumn.setPrefWidth(120);
        typeColumn.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);
                    setFont(Font.font("Arial", FontWeight.BOLD, 12));
                    
                    // Color code by transaction type
                    switch (item) {
                        case "DEPOSIT":
                        case "TRANSFER_IN":
                            setStyle("-fx-text-fill: #4CAF50;");
                            break;
                        case "WITHDRAWAL":
                        case "TRANSFER_OUT":
                            setStyle("-fx-text-fill: #f44336;");
                            break;
                        default:
                            setStyle("-fx-text-fill: #666666;");
                    }
                }
            }
        });
        
        // Description column
        TableColumn<Transaction, String> descColumn = new TableColumn<>("Description");
        descColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        descColumn.setPrefWidth(250);
        
        // Amount column
        TableColumn<Transaction, Double> amountColumn = new TableColumn<>("Amount");
        amountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amountColumn.setPrefWidth(100);
        amountColumn.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(String.format("£%.2f", Math.abs(item)));
                    setFont(Font.font("Arial", FontWeight.BOLD, 13));
                    
                    // Color code positive/negative
                    if (item >= 0) {
                        setStyle("-fx-text-fill: #4CAF50; -fx-alignment: CENTER-RIGHT;");
                    } else {
                        setStyle("-fx-text-fill: #f44336; -fx-alignment: CENTER-RIGHT;");
                    }
                }
            }
        });
        
        // Balance column
        TableColumn<Transaction, Double> balanceColumn = new TableColumn<>("Balance After");
        balanceColumn.setCellValueFactory(new PropertyValueFactory<>("balanceAfter"));
        balanceColumn.setPrefWidth(120);
        balanceColumn.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(String.format("£%.2f", item));
                    setStyle("-fx-alignment: CENTER-RIGHT; -fx-font-weight: bold;");
                }
            }
        });
        
        // Transaction ID column (hidden but useful for reference)
        TableColumn<Transaction, String> idColumn = new TableColumn<>("Transaction ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        idColumn.setPrefWidth(150);
        idColumn.setVisible(false);
        
        table.getColumns().addAll(
            dateColumn, typeColumn, descColumn, amountColumn, balanceColumn, idColumn
        );
        
        // Set placeholder text
        table.setPlaceholder(new javafx.scene.control.Label("No transactions to display"));
        
        return table;
    }
}