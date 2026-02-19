package src;

import java.util.Vector;

public class Main {
    public static void main(String[] args) {

        ProductInventory inventory = new ProductInventory();

        inventory.addProduct(new Product("P001", "Laptop", "Electronics", 999.99, 10, "TechCorp"));
        inventory.addProduct(new Product("P002", "T-Shirt", "Clothing", 19.99, 50, "FashionInc"));
        inventory.addProduct(new Product("P003", "Mouse", "Electronics", 29.99, 5, "TechCorp"));

        inventory.printAllProducts();
        inventory.printCapacityInfo();

        Vector<Product> electronics = inventory.getProductsByCategory("Electronics");
        System.out.println("Electronics: " + electronics.size());

        Vector<Product> lowStock = inventory.getLowStockProducts(10);
        System.out.println("Low stock items: " + lowStock.size());

        System.out.println("Total inventory value: $" + inventory.getTotalInventoryValue());


        OrderManager orderManager = new OrderManager();

        Order order1 = new Order("O001", "Alice", "2024-01-15");
        order1.addItem(new OrderItem("P001", "Laptop", 1, 999.99));
        order1.addItem(new OrderItem("P003", "Mouse", 2, 29.99));
        orderManager.addOrder(order1);

        Order order2 = new Order("O002", "Bob", "2024-01-16");
        order2.addItem(new OrderItem("P002", "T-Shirt", 3, 19.99));
        orderManager.addOrder(order2);

        orderManager.printAllOrders();
        System.out.println("Total revenue: $" + orderManager.getTotalRevenue());


        GenericContainer<String> stringContainer = new GenericContainer<String>();
        stringContainer.add("Hello");
        stringContainer.add("World");
        System.out.println("String size: " + stringContainer.size());

        GenericContainer<Integer> intContainer = new GenericContainer<Integer>();
        intContainer.add(10);
        intContainer.add(20);
        System.out.println("Integer first: " + intContainer.get(0));

        GenericContainer<Product> productContainer = new GenericContainer<Product>();
        productContainer.add(new Product("P001", "Laptop", "Electronics", 999.99, 10, "TechCorp"));
        System.out.println("Product size: " + productContainer.size());

        Vector<Integer> ints = new Vector<Integer>();
        ints.add(10);
        ints.add(20);
        ints.add(30);

        System.out.println("Sum: " + VectorUtils.sumNumbers(ints));
        System.out.println("Average: " + VectorUtils.averageNumbers(ints));

        Vector<Double> doubles = new Vector<Double>();
        doubles.add(2.5);
        doubles.add(3.5);

        System.out.println("Sum (double): " + VectorUtils.sumNumbers(doubles));
        System.out.println("Average (double): " + VectorUtils.averageNumbers(doubles));
    }
}
