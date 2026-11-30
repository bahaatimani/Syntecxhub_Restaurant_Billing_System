package com.syntecxhub.restaurantbilling;

import java.util.List;

public class Receipt {
    private final List<OrderItem> orderItems;
    private final double taxRatePercent;

    public Receipt(List<OrderItem> orderItems, double taxRatePercent) {
        this.orderItems = orderItems;
        this.taxRatePercent = taxRatePercent;
    }

    public double calculateSubtotal() {
        double subtotal = 0.0;

        for (OrderItem item : orderItems) {
            subtotal += item.getLineTotal();
        }

        return subtotal;
    }

    public double calculateTax() {
        return calculateSubtotal() * taxRatePercent / 100.0;
    }

    public double calculateTotal() {
        return calculateSubtotal() + calculateTax();
    }

    public void printReceipt() {
        System.out.println("\n========== ITEMIZED RECEIPT ==========");

        for (OrderItem item : orderItems) {
            System.out.printf("%s x%d - $%.2f%n",
                    item.getMenuItem().getName(),
                    item.getQuantity(),
                    item.getLineTotal());
        }

        System.out.println("---------------------------------------");
        System.out.printf("Subtotal: $%.2f%n", calculateSubtotal());
        System.out.printf("Tax (%.2f%%): $%.2f%n",
                taxRatePercent, calculateTax());
        System.out.printf("Total: $%.2f%n", calculateTotal());
    }
}