package com.zudio;

import java.util.List;

public class Billing {

    public void generateBill(List<Product> cart) {

        if (cart.isEmpty()) {
            System.out.println(ConsoleColors.RED + "Cart is Empty!" + ConsoleColors.RESET);
            return;
        }

        ConsoleUI.frame("ZUDIO BILL");

        double total = 0;

        for (Product p : cart) {
            double amount = p.getPrice() * p.getQuantity();
            System.out.println(p.getName() + "  x " + p.getQuantity() + " = ₹" + amount);
            total += amount;
        }

        System.out.println("\nTOTAL: ₹" + total);
        System.out.println(ConsoleColors.GREEN + "\n✔ Bill Generated Successfully!" + ConsoleColors.RESET);
    }
}
