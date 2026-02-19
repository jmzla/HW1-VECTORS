package src;

import java.util.Scanner;
import java.util.Vector;

public class InventorySystemMain {

    public static void main(String[] args) {

        ProductInventory inventory = new ProductInventory();
        OrderManager orderManager = new OrderManager();

        inventory.addProduct(new Product("P001", "Laptop", "Electronics", 999.99, 10, "TechCorp"));
        inventory.addProduct(new Product("P002", "T-Shirt", "Clothing", 19.99, 50, "FashionInc"));
        inventory.addProduct(new Product("P003", "Mouse", "Electronics", 29.99, 5, "TechCorp"));

        Order order1 = new Order("O001", "Alice", "2024-01-15");
        order1.addItem(new OrderItem("P001", "Laptop", 1, 999.99));
        order1.addItem(new OrderItem("P003", "Mouse", 2, 29.99));
        orderManager.addOrder(order1);

        Order order2 = new Order("O002", "Bob", "2024-01-16");
        order2.addItem(new OrderItem("P002", "T-Shirt", 3, 19.99));
        orderManager.addOrder(order2);

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                addProductMenu(sc, inventory);

            } else if (choice.equals("2")) {
                removeProductMenu(sc, inventory);

            } else if (choice.equals("3")) {
                findProductMenu(sc, inventory);

            } else if (choice.equals("4")) {
                inventory.printAllProducts();

            } else if (choice.equals("5")) {
                createOrderMenu(sc, orderManager);

            } else if (choice.equals("6")) {
                orderManager.printAllOrders();

            } else if (choice.equals("7")) {
                processOrderMenu(sc, orderManager);

            } else if (choice.equals("8")) {
                generateReports(inventory, orderManager);

            } else if (choice.equals("9")) {
                running = false;

            } else {
                System.out.println("Invalid option.");
            }
        }

        System.out.println("Goodbye.");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Inventory System Menu =====");
        System.out.println("1. Add Product");
        System.out.println("2. Remove Product");
        System.out.println("3. Find Product");
        System.out.println("4. List All Products");
        System.out.println("5. Create Order");
        System.out.println("6. View Orders");
        System.out.println("7. Process Order");
        System.out.println("8. Generate Reports");
        System.out.println("9. Exit");
        System.out.print("Choose: ");
    }

    private static void addProductMenu(Scanner sc, ProductInventory inventory) {
        System.out.print("Product ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Category: ");
        String cat = sc.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Stock quantity: ");
        int qty = Integer.parseInt(sc.nextLine());

        System.out.print("Supplier: ");
        String sup = sc.nextLine();

        inventory.addProduct(new Product(id, name, cat, price, qty, sup));
        System.out.println("Product added.");
    }

    private static void removeProductMenu(Scanner sc, ProductInventory inventory) {
        System.out.print("Enter product ID to remove: ");
        String id = sc.nextLine();

        boolean ok = inventory.removeProduct(id);
        if (ok) System.out.println("Removed.");
        else System.out.println("Not found.");
    }

    private static void findProductMenu(Scanner sc, ProductInventory inventory) {
        System.out.print("Enter product ID to find: ");
        String id = sc.nextLine();

        Product p = inventory.findProduct(id);
        if (p == null) System.out.println("Not found.");
        else System.out.println(p);
    }

    private static void createOrderMenu(Scanner sc, OrderManager orderManager) {
        System.out.print("Order ID: ");
        String orderId = sc.nextLine();

        System.out.print("Customer Name: ");
        String customer = sc.nextLine();

        System.out.print("Order Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        Order order = new Order(orderId, customer, date);

        boolean addMore = true;
        while (addMore) {
            System.out.print("Product ID: ");
            String pid = sc.nextLine();

            System.out.print("Product Name: ");
            String pname = sc.nextLine();

            System.out.print("Quantity: ");
            int qty = Integer.parseInt(sc.nextLine());

            System.out.print("Unit Price: ");
            double price = Double.parseDouble(sc.nextLine());

            order.addItem(new OrderItem(pid, pname, qty, price));

            System.out.print("Add another item? (y/n): ");
            String ans = sc.nextLine();
            if (!ans.equalsIgnoreCase("y")) addMore = false;
        }

        orderManager.addOrder(order);
        System.out.println("Order created.");
    }

    private static void processOrderMenu(Scanner sc, OrderManager orderManager) {
        System.out.print("Enter order ID: ");
        String id = sc.nextLine();

        Order o = orderManager.findOrder(id);
        if (o == null) {
            System.out.println("Order not found.");
            return;
        }

        System.out.println("Current status: " + o.getOrderStatus());
        System.out.println("Choose new status: Pending / Processing / Shipped / Delivered / Cancelled");
        String status = sc.nextLine();

        o.updateStatus(status);
        System.out.println("Updated status: " + o.getOrderStatus());
    }

    private static void generateReports(ProductInventory inventory, OrderManager orderManager) {
        System.out.println();
        System.out.println("===== Reports =====");

        System.out.println("Total products: " + inventory.getTotalProducts());
        System.out.println("Total inventory value: $" + inventory.getTotalInventoryValue());

        inventory.printCapacityReport();
        inventory.printProductsUsingEnumeration();

        System.out.println("Pending orders: " + orderManager.getPendingOrders().size());
        System.out.println("Order count: " + orderManager.getOrderCount());
        System.out.println("Total revenue (Delivered only): $" + orderManager.getTotalRevenue());

        Vector<Product> electronics = inventory.getProductsByCategory("Electronics");
        System.out.println("Electronics count: " + electronics.size());

        if (electronics.size() >= 2) {
            VectorUtils.swap(electronics, 0, 1);
            System.out.println("After swap (Electronics vector):");
            for (int i = 0; i < electronics.size(); i++) {
                System.out.println(electronics.get(i));
            }
        }

        Vector<Integer> ints = new Vector<Integer>();
        ints.add(10);
        ints.add(20);
        ints.add(30);
        System.out.println("Sum ints: " + VectorUtils.sumNumbers(ints));
        System.out.println("Avg ints: " + VectorUtils.averageNumbers(ints));

        Vector<Product> lowStock = inventory.getLowStockProducts(10);
        System.out.println("Low stock (<10) count: " + lowStock.size());

        System.out.println("===================");
    }
}
