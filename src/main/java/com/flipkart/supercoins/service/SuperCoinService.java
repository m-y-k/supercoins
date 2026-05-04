package com.flipkart.supercoins.service;

import com.flipkart.supercoins.entity.*;
import com.flipkart.supercoins.repository.InMemoryRepository;
import com.flipkart.supercoins.exception.SuperCoinException;
import java.util.List;

public class SuperCoinService {
    private final InMemoryRepository repo = new InMemoryRepository();
    private String loggedInUser = null;
    private int today = 1;

    public void setupUsers(List<User> userList) {
        for (User u : userList) {
            repo.saveUser(u);
        }
    }

    public void login(String name) {
        if (loggedInUser != null) throw new SuperCoinException("User already logged in");
        loggedInUser = name;
    }

    public void logout() { 
        loggedInUser = null; 
    }

    public void setDay(int day) { 
        this.today = day; 
    }

    public void earn(String orderId, int billAmount) {
        Wallet w = getAuthWallet();
        w.removeExpired(today);
        
        User u = repo.getUser(loggedInUser);
        int coins = 0;
        
        if (u.getTier() == Tier.REGULAR) {
            coins = (billAmount / 100) * 2;
            if (coins > 50) coins = 50;
        } else {
            coins = (billAmount / 100) * 4;
            if (coins > 100) coins = 100;
        }

        w.addCoins(coins, today, orderId, TransactionType.CREDIT);
        System.out.println("Earned " + coins + " coins, Balance =  " + w.calculateBalance());
    }

    public void spend(String orderId, int coins) {
        Wallet w = getAuthWallet();
        w.removeExpired(today);
        try {
            w.deduct(coins, today, orderId);
            System.out.println("Spent " + coins + " coins, Balance =  " + w.calculateBalance());
        } catch (SuperCoinException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }

    public void cancelOrder(String orderId) {
        Wallet w = getAuthWallet();
        w.removeExpired(today);
        
        Transaction found = null;
        for (Transaction t : w.getLedger()) {
            if (orderId.equals(t.getOrderId()) && t.getType() == TransactionType.DEBIT && t.getStatus() == TransactionStatus.COMPLETED) {
                found = t;
                break;
            }
        }

        if (found == null) throw new SuperCoinException("Transaction not found");
        w.addCoins(found.getAmount(), today, orderId, TransactionType.REFUND);
        System.out.println("Refunded " + found.getAmount() + " coins, Balance =  " + w.calculateBalance());
    }

    public void showStatus() {
        Wallet w = getAuthWallet();
        w.removeExpired(today);
        
        User u = repo.getUser(loggedInUser);
        System.out.println("Balance =  " + w.calculateBalance() + ", Tier = " + u.getTier());
    }

    public void printHistory() {
        for (Transaction t : getAuthWallet().getLedger()) {
            System.out.println(t);
        }
    }

    private Wallet getAuthWallet() {
        if (loggedInUser == null) throw new SuperCoinException("No active session");
        return repo.getWallet(loggedInUser);
    }
}