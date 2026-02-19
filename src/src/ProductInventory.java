package src;

import java.util.Enumeration;
import java.util.Vector;

public class ProductInventory {
    private Vector<Product> products;

    public ProductInventory() {
        products = new Vector<Product>();
    }

    public void addProduct(Product product) {
        if (product == null) {
            System.out.println("Product is null");
            return;
        }

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(product.getProductId())) {
                System.out.println("Duplicate productId: " + product.getProductId());
                return;
            }
        }

        products.add(product);
    }

    public boolean removeProduct(String productId) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(productId)) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public Product findProduct(String productId) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(productId)) {
                return products.get(i);
            }
        }
        return null;
    }

    public Vector<Product> getProductsByCategory(String category) {
        Vector<Product> result = new Vector<Product>();

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCategory().equalsIgnoreCase(category)) {
                result.add(products.get(i));
            }
        }

        return result;
    }

    public Vector<Product> getLowStockProducts(int threshold) {
        Vector<Product> result = new Vector<Product>();

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getQuantityInStock() < threshold) {
                result.add(products.get(i));
            }
        }

        return result;
    }

    public double getTotalInventoryValue() {
        double total = 0;

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            total = total + (p.getPrice() * p.getQuantityInStock());
        }

        return total;
    }

    public void updateStock(String productId, int quantityChange) {
        Product p = findProduct(productId);

        if (p == null) {
            System.out.println("Product not found");
            return;
        }

        int newQty = p.getQuantityInStock() + quantityChange;

        if (newQty < 0) {
            System.out.println("Not enough stock");
            return;
        }

        p.setQuantityInStock(newQty);
    }

    public void printAllProducts() {
        if (products.size() == 0) {
            System.out.println("Inventory is empty");
            return;
        }

        for (int i = 0; i < products.size(); i++) {
            System.out.println(products.get(i));
        }
    }

    public int getTotalProducts() {
        return products.size();
    }

    public void printCapacityInfo() {
        System.out.println("Size: " + products.size());
        System.out.println("Capacity: " + products.capacity());
    }

    public void optimizeCapacity() {
        products.trimToSize();
        System.out.println("Capacity optimized.");
    }

    public void ensureCapacity(int minCapacity) {
        products.ensureCapacity(minCapacity);
        System.out.println("Ensured capacity: " + minCapacity);
    }

    public void printCapacityReport() {
        int size = products.size();
        int capacity = products.capacity();

        double utilization = 0;
        if (capacity != 0) {
            utilization = ((double) size / capacity) * 100;
        }

        int remaining = capacity - size;

        System.out.println("----- Capacity Report -----");
        System.out.println("Current size: " + size);
        System.out.println("Current capacity: " + capacity);
        System.out.println("Capacity utilization: " + utilization + "%");
        System.out.println("Remaining before resize: " + remaining);
        System.out.println("---------------------------");
    }

    public void printProductsUsingEnumeration() {

        if (products.size() == 0) {
            System.out.println("Inventory is empty.");
            return;
        }

        Enumeration<Product> e = products.elements();

        System.out.println("Products (using Enumeration):");

        while (e.hasMoreElements()) {
            Product p = e.nextElement();
            System.out.println(p);
        }
    }

      /* Enumeration is a legacy interface from early versions of Java.
      It is mainly used with older collection classes like Vector and Hashtable.

        Iterator is preferred because:
      - It works with all modern collections (ArrayList, HashSet, etc.)
      - It allows safe removal of elements during iteration

      Enumeration should only be used when working with legacy classes
      or when specifically required (like in this assignment).*/
}
