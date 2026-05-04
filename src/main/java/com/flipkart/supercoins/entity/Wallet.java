package com.flipkart.supercoins.entity;

import com.flipkart.supercoins.exception.SuperCoinException;
import java.util.*;

public class Wallet {
    private LinkedList<CoinBatch> activeCoins = new LinkedList<>();
    private List<Transaction> ledger = new ArrayList<>();

    public void removeExpired(int currentDay) {
        int totalExpired = 0;
        Iterator<CoinBatch> it = activeCoins.iterator();
        while (it.hasNext()) {
            CoinBatch batch = it.next();
            if (batch.getExpiryDay() < currentDay) {
                totalExpired += batch.getAmount();
                it.remove();
            }
        }
        if (totalExpired > 0) {
            Transaction txn = new Transaction(currentDay, TransactionType.EXPIRY, totalExpired, null, TransactionStatus.COMPLETED);
            ledger.add(txn);
        }
    }

    public void addCoins(int amount, int currentDay, String orderId, TransactionType type) {
        CoinBatch coinBatch = new CoinBatch(amount, currentDay + 30);
        activeCoins.add(coinBatch);
        
        Transaction txn = new Transaction(currentDay, type, amount, orderId, TransactionStatus.COMPLETED);
        ledger.add(txn);
    }

    public void deduct(int amount, int currentDay, String orderId) {
        if (calculateBalance() < amount) {
            Transaction txn  = new Transaction(currentDay, TransactionType.DEBIT, amount, orderId, TransactionStatus.REJECTED);
            ledger.add(txn);
            throw new SuperCoinException("Insufficient balance, current balance = " + calculateBalance() + ", attempted to spend = " + amount);
        }

        int remaining = amount;
        while (remaining > 0) {
            CoinBatch oldest = activeCoins.peekFirst();
            if (oldest.getAmount() <= remaining) {
                remaining -= oldest.getAmount();
                activeCoins.removeFirst();
            } else {
                oldest.setAmount(oldest.getAmount() - remaining);
                remaining = 0;
            }
        }
        Transaction txn = new Transaction(currentDay, TransactionType.DEBIT, amount, orderId, TransactionStatus.COMPLETED);
        ledger.add(txn);
    }

    public int calculateBalance() {
        int total = 0;
        for (CoinBatch b : activeCoins) {
            total += b.getAmount();
        }
        return total;
    }

    public List<Transaction> getLedger() {
        return ledger;
    }
}