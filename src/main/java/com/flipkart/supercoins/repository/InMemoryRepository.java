package com.flipkart.supercoins.repository;

import com.flipkart.supercoins.entity.*;
import java.util.*;

public class InMemoryRepository {
    private Map<String, User> users = new HashMap<>();
    private Map<String, Wallet> wallets = new HashMap<>();

    public void saveUser(User user) { 
        users.put(user.getName(), user);

        if (!wallets.containsKey(user.getName())) {
            wallets.put(user.getName(), new Wallet());
        }
     }
    public User getUser(String name) { 
        return users.get(name); 
    }

    public void saveWallet(String name, Wallet wallet) { 
        wallets.put(name, wallet); 
    }

    public Wallet getWallet(String name) { 
        return wallets.get(name); 

    }
}