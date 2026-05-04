package com.flipkart.supercoins.entity;

public class CoinBatch {
    private int amount;
    private int expiryDay;

    public CoinBatch(int amount, int expiryDay) {
        this.amount = amount;
        this.expiryDay = expiryDay;
    }

    public int getAmount() { 
        return amount;
    }

    public void setAmount(int amount) { 
        this.amount = amount;
    }
    public int getExpiryDay() { 
        return expiryDay; 
    }
}