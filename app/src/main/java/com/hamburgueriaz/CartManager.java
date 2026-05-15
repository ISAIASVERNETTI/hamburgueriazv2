package com.hamburgueriaz;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private List<CartItem> items;
    private final double DELIVERY_FEE = 8.0;
    private boolean isDelivery = true;

    private CartManager() {
        items = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addItem(String name, int quantity, double price) {
        items.add(new CartItem(name, quantity, price));
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setDelivery(boolean delivery) {
        this.isDelivery = delivery;
    }

    public boolean isDelivery() {
        return isDelivery;
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (CartItem item : items) {
            subtotal += item.getPrice() * item.getQuantity();
        }
        return subtotal;
    }

    public double calculateTotal() {
        double total = calculateSubtotal();
        if (isDelivery && !items.isEmpty()) {
            total += DELIVERY_FEE;
        }
        return total;
    }

    public void clear() {
        items.clear();
        isDelivery = true;
    }

    public static class CartItem {
        private String name;
        private int quantity;
        private double price;

        public CartItem(String name, int quantity, double price) {
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public String getName() { return name; }
        public int getQuantity() { return quantity; }
        public double getPrice() { return price; }
    }
}