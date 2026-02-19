package src;

import java.util.ArrayList;
import java.util.Random;
import java.util.Vector;

public class VectorComparisonDemo {
    public static void main(String[] args) {
        int n = 10000;
        int accessCount = 1000;

        Vector<Product> v = new Vector<Product>();
        ArrayList<Product> a = new ArrayList<Product>();

        v.add(new Product("P001", "Laptop", "Electronics", 999.99, 10, "TechCorp"));
        v.add(new Product("P002", "T-Shirt", "Clothing", 19.99, 50, "FashionInc"));

        a.add(new Product("P001", "Laptop", "Electronics", 999.99, 10, "TechCorp"));
        a.add(new Product("P002", "T-Shirt", "Clothing", 19.99, 50, "FashionInc"));

        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            v.add(new Product("V" + i, "Item" + i, "Test", 1.0, 1, "S"));
        }
        long end = System.nanoTime();
        long vectorAddTime = end - start;

        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            a.add(new Product("A" + i, "Item" + i, "Test", 1.0, 1, "S"));
        }
        end = System.nanoTime();
        long arrayListAddTime = end - start;

        Random r = new Random();

        start = System.nanoTime();
        for (int i = 0; i < accessCount; i++) {
            int index = r.nextInt(v.size());
            v.get(index);
        }
        end = System.nanoTime();
        long vectorGetTime = end - start;

        start = System.nanoTime();
        for (int i = 0; i < accessCount; i++) {
            int index = r.nextInt(a.size());
            a.get(index);
        }
        end = System.nanoTime();
        long arrayListGetTime = end - start;

        long memVector = getUsedMemory();
        long memArrayList = getUsedMemory();

        System.out.println("===== Vector vs ArrayList =====");
        System.out.println("Add " + n + " products:");
        System.out.println("Vector add time: " + vectorAddTime + " ns");
        System.out.println("ArrayList add time: " + arrayListAddTime + " ns");
        System.out.println();

        System.out.println("Access " + accessCount + " random products:");
        System.out.println("Vector get time: " + vectorGetTime + " ns");
        System.out.println("ArrayList get time: " + arrayListGetTime + " ns");
        System.out.println();

        System.out.println("Approx memory (not exact):");
        System.out.println("Vector used memory: " + memVector + " bytes");
        System.out.println("ArrayList used memory: " + memArrayList + " bytes");
        System.out.println();

        System.out.println("----- Summary -----");
        System.out.println("Vector is synchronized (thread-safe) so it can be slower.");
        System.out.println("ArrayList is usually faster for normal single-thread programs.");
        System.out.println("Use Vector if multiple threads will modify the list.");
        System.out.println("Use ArrayList if you want better performance and no thread issues.");
    }

    private static long getUsedMemory() {
        Runtime rt = Runtime.getRuntime();
        return rt.totalMemory() - rt.freeMemory();
    }
}
