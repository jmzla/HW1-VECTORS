Inventory Management System Homework 1 – Vector-Based Inventory
Management System

------------------------------------------------------------------------

1.  Brief Description of Each Class

Product.java Represents a product in the store. Contains product ID,
name, category, price, quantity in stock, and supplier. Includes
getters, setters, equals, hashCode, and toString methods.

ProductInventory.java Manages products using Vector. Allows adding,
removing, finding, updating stock, filtering by category, checking low
stock, calculating total inventory value, and managing Vector capacity.
Also demonstrates Enumeration usage.

OrderItem.java Represents one item inside an order. Stores product ID,
product name, quantity, unit price, and calculates subtotal.

Order.java Represents a customer order. Uses Vector to store items.
Supports adding/removing items, calculating total cost, updating order
status, and printing order details.

OrderManager.java Manages all orders using Vector. Allows adding orders,
finding orders, filtering by status or customer, canceling orders, and
calculating total revenue from delivered orders.

VectorUtils.java Contains generic utility methods including: - swap
elements - find maximum value - count matches - filter elements - sum
and average numbers (bounded generics)

GenericContainer.java A generic wrapper around Vector. Demonstrates
reusable, type-safe container design.

VectorComparisonDemo.java Compares performance between Vector and
ArrayList. Measures add time and access time and prints summary.

InventorySystemMain.java Main application class with interactive menu.
Demonstrates the complete system working together.

InventorySystemTests.java Contains additional test cases to verify
functionality and edge cases.

------------------------------------------------------------------------

2.  How to Compile and Run

To compile all files: using any java compiler

To run the main system: java InventorySystemMain

To run performance comparison: java VectorComparisonDemo

To run test cases: java InventorySystemTests

------------------------------------------------------------------------

3.  Assumptions Made

-   Product IDs are unique.
-   Order status must be: Pending, Processing, Shipped, Delivered, or
    Cancelled.
-   Stock quantity cannot go below zero.
-   Memory measurement is approximate.
-   Input validation is basic (student-level).

------------------------------------------------------------------------

4.  Challenges Encountered

-   Understanding how Vector capacity works.
-   Learning how trimToSize() and ensureCapacity() affect capacity.
-   Writing generic methods using and .
-   Making findMax work with Comparable types.
-   Understanding difference between Enumeration and Iterator.

------------------------------------------------------------------------

5.  What I Learned About Vectors and Generics

Vectors: - Vector is synchronized (thread-safe). - Vector has both size
and capacity. - Capacity increases automatically when needed. -
trimToSize() reduces unused capacity. - Enumeration is legacy but still
supported. - Vector is usually slower than ArrayList in single-thread
programs.

Generics: - Generics provide type safety at compile time. - allows
reusable classes and methods. - restricts allowed types. - Generics
reduce casting and runtime errors. - Comparable is needed for generic
max methods.
