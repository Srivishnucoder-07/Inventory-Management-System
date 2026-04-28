 Inventory Management System

Inventory Management System is a console-based Java application developed using the Java Collections Framework. It helps manage products, stock quantities, transaction history, sorting, and inventory statistics efficiently.

 Features

* Add new products
* Update product quantity
* Search product by SKU
* View products in sorted order
* Low stock alerts
* Transaction history
* Inventory statistics
* Undo last quantity update
* Menu-driven console interface

Java Collections Used

* **HashSet** – Unique product SKU management
* **HashMap** – Store product records
* **LinkedList** – Inventory transaction history
* **Stack** – Undo/Redo operations
* **Queue** – Pending inventory updates
* **TreeSet** – Sorted product display

Technologies Used

* Java
* OOP Concepts
* Collections Framework
* Eclipse / IntelliJ IDEA / VS Code

 Project Structure

```text
InventoryManagementSystem.java
README.md
```

## How to Run

Compile

```bash
javac InventoryManagementSystem.java
```

### Run

```bash
java InventoryManagementSystem
```
 Main Menu

```text
=== INVENTORY MANAGEMENT SYSTEM ===
1. Add Product
2. Update Quantity
3. View Products (Sorted)
4. Search Products
5. Low Stock Alerts
6. Transaction History
7. Inventory Statistics
8. Undo Last Update
9. Exit
```

 Sample Output

```text
=== ADD NEW PRODUCT ===
Enter SKU: PROD001
Enter Name: Laptop
Enter Category: Electronics
Enter Price: 75000
Enter Quantity: 25

Product added successfully!
```

 Concepts Implemented

* Comparable Interface
* Comparator Interface
* Generic Methods
* Menu Driven Programming
* Real-time Stock Handling

 Future Enhancements

* JDBC + MySQL Integration
* Java Swing GUI
* Billing System
* Login Authentication
* Export Reports to PDF / Excel

 Author
Srivishnu
