package src;

import java.util.Vector;

public class InventorySystemTests {
    public static void main(String[] args) {

        ProductInventory inv = new ProductInventory();

        System.out.println("Test empty inventory:");
        inv.printAllProducts();
        System.out.println("Find in empty: " + inv.findProduct("P001"));
        System.out.println("Remove in empty: " + inv.removeProduct("P001"));
        System.out.println();

        inv.addProduct(new Product("P001", "Laptop", "Electronics", 999.99, 10, "TechCorp"));
        inv.addProduct(new Product("P002", "T-Shirt", "Clothing", 19.99, 50, "FashionInc"));

        System.out.println("Test duplicate add:");
        inv.addProduct(new Product("P001", "Laptop2", "Electronics", 999.99, 10, "TechCorp"));
        System.out.println();

        System.out.println("Test find:");
        System.out.println(inv.findProduct("P002"));
        System.out.println();

        System.out.println("Test update stock:");
        inv.updateStock("P001", -5);
        System.out.println(inv.findProduct("P001"));
        inv.updateStock("P001", -100);
        System.out.println();

        System.out.println("Test capacity:");
        inv.printCapacityReport();
        inv.ensureCapacity(100);
        inv.printCapacityReport();
        inv.optimizeCapacity();
        inv.printCapacityReport();
        System.out.println();

        System.out.println("Test generics:");
        Vector<Integer> nums = new Vector<Integer>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        System.out.println("Sum: " + VectorUtils.sumNumbers(nums));
        System.out.println("Avg: " + VectorUtils.averageNumbers(nums));
    }
}
