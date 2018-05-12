package com.inventory;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Inventory {

    private Map<String, Product> products = new LinkedHashMap<>();
    private List<String> activityLog = new ArrayList<>();
    private int nextId = 1001;

    public Product addProduct(String name, Product.Category category, double price,
                              int quantity, int reorderLevel, String supplier) {
        String id = "P" + nextId++;
        Product p = new Product(id, name, category, price, quantity, reorderLevel, supplier);
        products.put(id, p);
        log("ADD", "Added product: " + name + " (ID: " + id + ")");
        return p;
    }

    public void restock(String id, int amount) {
        Product p = getOrThrow(id);
        p.addStock(amount);
        log("RESTOCK", "Restocked " + p.getName() + " by " + amount + " units");
    }

    public void sell(String id, int amount) {
        Product p = getOrThrow(id);
        p.removeStock(amount);
        log("SELL", "Sold " + amount + " of " + p.getName());
    }

    public boolean removeProduct(String id) {
        Product p = products.remove(id);
        if (p != null) log("REMOVE", "Removed product: " + p.getName());
        return p != null;
    }

    public Product findById(String id) { return products.get(id); }

    public List<Product> searchByName(String query) {
        return products.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Product> getByCategory(Product.Category category) {
        return products.values().stream()
                .filter(p -> p.getCategory() == category)
                .collect(Collectors.toList());
    }

    public List<Product> getLowStockProducts() {
        return products.values().stream().filter(Product::isLowStock).collect(Collectors.toList());
    }

    public List<Product> getOutOfStockProducts() {
        return products.values().stream().filter(Product::isOutOfStock).collect(Collectors.toList());
    }

    public List<Product> getAllSortedByPrice(boolean ascending) {
        return products.values().stream()
                .sorted(ascending
                        ? Comparator.comparingDouble(Product::getPrice)
                        : Comparator.comparingDouble(Product::getPrice).reversed())
                .collect(Collectors.toList());
    }

    public List<Product> getAllSortedByName() {
        return products.values().stream()
                .sorted(Comparator.comparing(Product::getName))
                .collect(Collectors.toList());
    }

    public double getTotalInventoryValue() {
        return products.values().stream().mapToDouble(Product::getTotalValue).sum();
    }

    public List<Product> getAllProducts() { return new ArrayList<>(products.values()); }
    public List<String> getActivityLog() { return new ArrayList<>(activityLog); }
    public int size() { return products.size(); }

    private Product getOrThrow(String id) {
        Product p = products.get(id);
        if (p == null) throw new NoSuchElementException("Product not found: " + id);
        return p;
    }

    private void log(String type, String message) {
        activityLog.add(String.format("[%s] %s — %s", new java.util.Date(), type, message));
    }

    public void exportToCSV(String filename) throws IOException {
        try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
            w.println("ID,Name,Category,Price,Quantity,ReorderLevel,Supplier,TotalValue");
            for (Product p : products.values()) {
                w.printf("%s,%s,%s,%.2f,%d,%d,%s,%.2f%n",
                        p.getId(), p.getName(), p.getCategory(),
                        p.getPrice(), p.getQuantity(), p.getReorderLevel(),
                        p.getSupplier(), p.getTotalValue());
            }
        }
    }
}
