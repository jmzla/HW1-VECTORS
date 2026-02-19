package src;

import java.util.Vector;

public class OrderManager {
    private Vector<Order> orders;

    public OrderManager() {
        orders = new Vector<Order>();
    }

    public void addOrder(Order order) {
        if (order == null) return;
        orders.add(order);
    }

    public Order findOrder(String orderId) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderId().equals(orderId)) {
                return orders.get(i);
            }
        }
        return null;
    }

    public Vector<Order> getOrdersByStatus(String status) {
        Vector<Order> result = new Vector<Order>();

        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderStatus().equalsIgnoreCase(status)) {
                result.add(orders.get(i));
            }
        }

        return result;
    }

    public Vector<Order> getOrdersByCustomer(String customerName) {
        Vector<Order> result = new Vector<Order>();

        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getCustomerName().equalsIgnoreCase(customerName)) {
                result.add(orders.get(i));
            }
        }

        return result;
    }

    public double getTotalRevenue() {
        double total = 0.0;

        for (int i = 0; i < orders.size(); i++) {
            Order o = orders.get(i);
            if (o.getOrderStatus().equals("Delivered")) {
                total = total + o.calculateTotal();
            }
        }

        return total;
    }

    public void cancelOrder(String orderId) {
        Order o = findOrder(orderId);
        if (o == null) {
            System.out.println("Order not found");
            return;
        }
        o.updateStatus("Cancelled");
    }

    public void printAllOrders() {
        if (orders.size() == 0) {
            System.out.println("No orders.");
            return;
        }

        for (int i = 0; i < orders.size(); i++) {
            orders.get(i).printOrder();
        }
    }

    public Vector<Order> getPendingOrders() {
        return getOrdersByStatus("Pending");
    }

    public int getOrderCount() {
        return orders.size();
    }
}
