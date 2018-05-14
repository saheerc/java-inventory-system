package com.inventory;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static Inventory inventory = new Inventory();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();
        System.out.println("==============================");
        System.out.println("   Inventory System v1.0      ");
        System.out.println("==============================");

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": addProduct(); break;
                case "2": restockProduct(); break;
                case "3": sellProduct(); break;
                case "4": searchProduct(); break;
                case "5": listAll(); break;
                case "6": listLowStock(); break;
                case "7": categoryFilter(); break;
                case "8": sortProducts(); break;
                case "9": inventoryReport(); break;
                case "10": exportCSV(); break;
                case "0":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void printMenu() {
        System.out.printf("%nInventory: %d products | Total value: $%.2f%n",
                inventory.size(), inventory.getTotalInventoryValue());
        System.out.println("1. Add Product    2. Restock    3. Sell");
        System.out.println("4. Search         5. List All   6. Low Stock");
        System.out.println("7. By Category    8. Sort       9. Report");
        System.out.println("10. Export CSV    0. Exit");
    }

    private static void addProduct() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Category (ELECTRONICS/CLOTHING/FOOD/FURNITURE/STATIONERY/OTHER): ");
        Product.Category cat;
        try { cat = Product.Category.valueOf(scanner.nextLine().trim().toUpperCase()); }
        catch (Exception e) { cat = Product.Category.OTHER; }
        System.out.print("Price: $");
        double price = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Initial quantity: ");
        int qty = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Reorder level: ");
        int reorder = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Supplier: ");
        String supplier = scanner.nextLine().trim();
        Product p = inventory.addProduct(name, cat, price, qty, reorder, supplier);
        System.out.println("Added: " + p);
    }

    private static void restockProduct() {
        System.out.print("Product ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Quantity to add: ");
        try {
            inventory.restock(id, Integer.parseInt(scanner.nextLine().trim()));
            System.out.println("Restocked. New qty: " + inventory.findById(id).getQuantity());
        } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }

    private static void sellProduct() {
        System.out.print("Product ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Quantity to sell: ");
        try {
            inventory.sell(id, Integer.parseInt(scanner.nextLine().trim()));
            System.out.println("Sold. Remaining: " + inventory.findById(id).getQuantity());
        } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }

    private static void searchProduct() {
        System.out.print("Search name: ");
        List<Product> results = inventory.searchByName(scanner.nextLine().trim());
        if (results.isEmpty()) { System.out.println("No results."); return; }
        results.forEach(System.out::println);
    }

    private static void listAll() {
        inventory.getAllProducts().forEach(System.out::println);
    }

    private static void listLowStock() {
        List<Product> low = inventory.getLowStockProducts();
        if (low.isEmpty()) { System.out.println("No low stock products."); return; }
        System.out.println("--- Low Stock Products ---");
        low.forEach(System.out::println);
    }

    private static void categoryFilter() {
        System.out.print("Category (ELECTRONICS/CLOTHING/FOOD/FURNITURE/STATIONERY/OTHER): ");
        try {
            Product.Category cat = Product.Category.valueOf(scanner.nextLine().trim().toUpperCase());
            inventory.getByCategory(cat).forEach(System.out::println);
        } catch (Exception e) { System.out.println("Invalid category."); }
    }

    private static void sortProducts() {
        System.out.println("Sort by: 1=Name  2=Price Asc  3=Price Desc");
        switch (scanner.nextLine().trim()) {
            case "2": inventory.getAllSortedByPrice(true).forEach(System.out::println); break;
            case "3": inventory.getAllSortedByPrice(false).forEach(System.out::println); break;
            default: inventory.getAllSortedByName().forEach(System.out::println);
        }
    }

    private static void inventoryReport() {
        System.out.printf("%n=== Inventory Report ===%n");
        System.out.printf("Total products   : %d%n", inventory.size());
        System.out.printf("Total value      : $%.2f%n", inventory.getTotalInventoryValue());
        System.out.printf("Low stock items  : %d%n", inventory.getLowStockProducts().size());
        System.out.printf("Out of stock     : %d%n", inventory.getOutOfStockProducts().size());
    }

    private static void exportCSV() {
        try {
            inventory.exportToCSV("inventory_export.csv");
            System.out.println("Exported to inventory_export.csv");
        } catch (Exception e) { System.out.println("Export failed: " + e.getMessage()); }
    }

    private static void seedData() {
        inventory.addProduct("Laptop", Product.Category.ELECTRONICS, 899.99, 15, 5, "TechSuppliers Ltd");
        inventory.addProduct("Office Chair", Product.Category.FURNITURE, 249.99, 8, 3, "FurniPro");
        inventory.addProduct("A4 Paper (500 sheets)", Product.Category.STATIONERY, 6.99, 200, 50, "PaperWorks");
        inventory.addProduct("USB-C Cable", Product.Category.ELECTRONICS, 12.99, 4, 10, "TechSuppliers Ltd");
        inventory.addProduct("Coffee Beans (1kg)", Product.Category.FOOD, 14.99, 30, 10, "BeanSource");
        inventory.addProduct("Wireless Mouse", Product.Category.ELECTRONICS, 39.99, 20, 8, "TechSuppliers Ltd");
    }
}
