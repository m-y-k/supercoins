package com.flipkart.supercoins;

import com.flipkart.supercoins.entity.*;
import com.flipkart.supercoins.service.*;
import java.util.Arrays;

public class Driver {
    public static void main(String[] args) {
        SuperCoinService service = new SuperCoinService();

        service.setupUsers(Arrays.asList(
            new User("u1", Tier.REGULAR), 
            new User("u2", Tier.PLUS)
        ));

        service.setDay(1);
        service.login("u1");
        service.earn("O-101", 3000); // Day 1, earn 50 coins

        service.setDay(10);
        service.earn("O-102", 5000); // Day 10, earn 50 coins

        service.setDay(15);
        service.spend("O-103", 30);  // Day 15, spend 30 (20 left)

        service.setDay(35);
        service.showStatus();           // Day 35, 20 from Day 1 should expire. Balance= 50.

        service.spend("O-104", 100); // Fails due to insufficient ballance
        service.spend("O-105", 40);  // spends 40 from day 1, balance = 10

        service.setDay(36);
        service.cancelOrder("O-105");     // refund 40, balance = 50.

        service.printHistory();
        service.logout();

    }
}