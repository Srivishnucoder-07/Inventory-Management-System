package projectsystem;
import java.util.*;


class Product implements Comparable<Product> {
    String sku;
    String name;
    String category;
    double price;
    int quantity;

    public Product(String sku, String name, String category, double price, int quantity) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public double getValue() {
        return price * quantity;
    }

    @Override
    public int compareTo(Product p) {
        return this.sku.compareTo(p.sku); // Natural sorting by SKU
    }

    @Override
    public String toString() {
        return String.format("%-10s %-15s %-15s ₹%-10.2f %-5d ₹%-10.2f",
                sku, name, category, price, quantity, getValue());
    }
}

// Custom Comparators
class SortByPrice implements Comparator<Product> {
    public int compare(Product a, Product b) {
        return Double.compare(a.price, b.price);
    }
}

class SortByName implements Comparator<Product> {
    public int compare(Product a, Product b) {
        return a.name.compareToIgnoreCase(b.name);
    }
}

class SortByValue implements Comparator<Product> {
    public int compare(Product a, Product b) {
        return Double.compare(b.getValue(), a.getValue());
    }
}

// Undo operation record
class UpdateRecord {
    String sku;
    int oldQty;

    public UpdateRecord(String sku, int oldQty) {
        this.sku = sku;
        this.oldQty = oldQty;
    }
}

public class InventoryManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static HashSet<String> skuSet = new HashSet<>();
    static HashMap<String, Product> inventory = new HashMap<>();

    static LinkedList<String> transactionHistory = new LinkedList<>();
    static Stack<UpdateRecord> undoStack = new Stack<>();
    static Queue<String> pendingUpdates = new LinkedList<>();

    public static void main(String[] args) {

        preloadProducts();

        while (true) {
            System.out.println("\n=== INVENTORY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Product");
            System.out.println("2. Update Quantity");
            System.out.println("3. View Products (Sorted)");
            System.out.println("4. Search Products");
            System.out.println("5. Low Stock Alerts");
            System.out.println("6. Transaction History");
            System.out.println("7. Inventory Statistics");
            System.out.println("8. Undo Last Update");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    updateQuantity();
                    break;
                case 3:
                    viewProducts();
                    break;
                case 4:
                    searchProduct();
                    break;
                case 5:
                    lowStockAlerts();
                    break;
                case 6:
                    transactionHistory();
                    break;
                case 7:
                    inventoryStats();
                    break;
                case 8:
                    undoLastUpdate();
                    break;
                case 9:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static void preloadProducts() {
        addSample(new Product("PROD003", "Notebook", "Stationery", 50, 100));
        addSample(new Product("PROD004", "Pen", "Stationery", 10, 200));
        addSample(new Product("PROD005", "Keyboard", "Electronics", 1500, 3));
    }

    static void addSample(Product p) {
        skuSet.add(p.sku);
        inventory.put(p.sku, p);
    }

    static void addProduct() {
        System.out.println("\n=== ADD NEW PRODUCT ===");

        System.out.print("Enter SKU: ");
        String sku = sc.nextLine();

        if (skuSet.contains(sku)) {
            System.out.println("SKU already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        Product p = new Product(sku, name, category, price, qty);

        skuSet.add(sku);
        inventory.put(sku, p);

        transactionHistory.addFirst("ADD: " + sku + " - " + name + " (Qty: " + qty + ")");

        System.out.println("✅ Product added successfully!");

        if (qty < 10)
            System.out.println("⚠️ Low stock alert for " + sku + "!");
    }

    static void updateQuantity() {
        System.out.print("\nEnter SKU to update: ");
        String sku = sc.nextLine();

        if (!inventory.containsKey(sku)) {
            System.out.println("Product not found!");
            return;
        }

        Product p = inventory.get(sku);

        System.out.print("Enter new quantity: ");
        int newQty = sc.nextInt();
        sc.nextLine();

        undoStack.push(new UpdateRecord(sku, p.quantity));

        transactionHistory.addFirst("UPDATE: " + sku + " changed from " + p.quantity + " to " + newQty);

        p.quantity = newQty;

        System.out.println("✅ Quantity updated successfully!");
    }

    static void viewProducts() {
        System.out.print("\nSort by (sku/price/value/name): ");
        String type = sc.nextLine();

        List<Product> list = new ArrayList<>(inventory.values());

        switch (type.toLowerCase()) {
            case "price":
                Collections.sort(list, new SortByPrice());
                break;
            case "value":
                Collections.sort(list, new SortByValue());
                break;
            case "name":
                Collections.sort(list, new SortByName());
                break;
            default:
                Collections.sort(list); // Comparable SKU
        }

        System.out.println("\n=== PRODUCTS ===");
        System.out.println("SKU        Name            Category        Price       Qty   Value");
        System.out.println("------------------------------------------------------------------");

        for (Product p : list)
            System.out.println(p);
    }

    static void searchProduct() {
        System.out.print("\nEnter SKU: ");
        String sku = sc.nextLine();

        if (inventory.containsKey(sku))
            System.out.println(inventory.get(sku));
        else
            System.out.println("Product not found!");
    }

    static void lowStockAlerts() {
        System.out.println("\n=== LOW STOCK ALERTS ===");

        int count = 1;
        for (Product p : inventory.values()) {
            if (p.quantity < 10) {
                System.out.println(count + ". " + p.sku + " - " + p.name +
                        " (Stock: " + p.quantity + ")");
                count++;
            }
        }
    }

    static void transactionHistory() {
        System.out.print("\nEnter number of transactions to view: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("\n=== LAST " + n + " TRANSACTIONS ===");

        for (int i = 0; i < Math.min(n, transactionHistory.size()); i++) {
            System.out.println(transactionHistory.get(i));
        }
    }

    static void inventoryStats() {
        int totalProducts = inventory.size();
        double totalValue = 0;

        for (Product p : inventory.values())
            totalValue += p.getValue();

        System.out.println("\n=== INVENTORY STATISTICS ===");
        System.out.println("Total Products: " + totalProducts);
        System.out.printf("Total Inventory Value: ₹%.2f\n", totalValue);
    }

    static void undoLastUpdate() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return;
        }

        UpdateRecord r = undoStack.pop();

        Product p = inventory.get(r.sku);
        p.quantity = r.oldQty;

        System.out.println("✅ Last update undone!");
        System.out.println("Quantity for " + r.sku + " reverted to " + r.oldQty);
    }

    // Generic reusable display method
    public static <T> void printList(List<T> list) {
        for (T item : list)
            System.out.println(item);
    }
}
