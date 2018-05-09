package com.inventory;

public class Product {

    public enum Category { ELECTRONICS, CLOTHING, FOOD, FURNITURE, STATIONERY, OTHER }

    private String id;
    private String name;
    private Category category;
    private double price;
    private int quantity;
    private int reorderLevel;
    private String supplier;

    public Product(String id, String name, Category category, double price, int quantity, int reorderLevel, String supplier) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
        this.supplier = supplier;
    }

    public void addStock(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        quantity += amount;
    }

    public void removeStock(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (amount > quantity) throw new IllegalStateException("Insufficient stock for: " + name);
        quantity -= amount;
    }

    public boolean isLowStock() { return quantity <= reorderLevel; }
    public boolean isOutOfStock() { return quantity == 0; }
    public double getTotalValue() { return price * quantity; }

    public String getId() { return id; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public int getReorderLevel() { return reorderLevel; }
    public String getSupplier() { return supplier; }

    public void setPrice(double price) { this.price = price; }
    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }

    @Override
    public String toString() {
        String stockStatus = isOutOfStock() ? " [OUT OF STOCK]" : isLowStock() ? " [LOW STOCK]" : "";
        return String.format("[%s] %-25s %-12s $%8.2f  Qty: %4d%s",
                id, name, category, price, quantity, stockStatus);
    }
}
