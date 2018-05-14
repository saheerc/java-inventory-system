# Java Inventory System

A product inventory management system with stock tracking, low-stock alerts, activity logging, category filtering, sorting, and CSV export. Built with Maven.

## Features

- Add products with category, price, reorder level, and supplier
- Restock and sell operations with validation
- Low stock and out-of-stock alerts
- Filter by category
- Sort by name or price (ascending/descending)
- Total inventory value calculation
- Activity log for all operations
- CSV export

## Tech Stack

- Java 11
- Maven
- OOP — Enums, Streams, Collections, File I/O

## Getting Started

```bash
git clone https://github.com/saheerc/java-inventory-system.git
cd java-inventory-system
mvn compile
mvn exec:java -Dexec.mainClass="com.inventory.Main"
```

## Project Structure

```
java-inventory-system/
├── pom.xml
└── src/main/java/com/inventory/
    ├── Product.java
    ├── Inventory.java
    └── Main.java
```

---

Built with Java & Maven
