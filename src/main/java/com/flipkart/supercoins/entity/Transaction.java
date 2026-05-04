package com.flipkart.supercoins.entity;

public class Transaction {
    private int day;
    private TransactionType type;
    private int amount;
    private String orderId;
    private TransactionStatus status;

    public Transaction(int day, TransactionType type, int amount, String orderId, TransactionStatus status) {
        this.day = day;
        this.type = type;
        this.amount = amount;
        this.orderId = orderId;
        this.status = status;


    }

    public String getOrderId() { 
        return orderId; 
    }

    public TransactionType getType() { 
        return type; 
    }
    
    public TransactionStatus getStatus() { 
        return status; 

    }
    
    public int getAmount() { 
        return amount; 
    }

    @Override
    public String toString() {
        return "[Day " + day + "] " + type + " " + amount + (orderId != null ? " (" + orderId + ")" : "") + " - " + status;
    }
}