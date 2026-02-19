package src;

import java.util.Vector;

    public class Order {
        private String orderId;
        private String customerName;
        private String orderDate;
        private Vector<OrderItem> items;
        private String orderStatus;

        public Order(String orderId, String customerName, String orderDate) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.orderDate = orderDate;
            this.items = new Vector<OrderItem>();
            this.orderStatus = "Pending";
        }

        public void addItem(OrderItem item) {
            if (item == null) return;
            items.add(item);
        }

        public boolean removeItem(String productId) {
            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).getProductId().equals(productId)) {
                    items.remove(i);
                    return true;
                }
            }
            return false;
        }

        public OrderItem findItem(String productId) {
            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).getProductId().equals(productId)) {
                    return items.get(i);
                }
            }
            return null;
        }

        public double calculateTotal() {
            double total = 0.0;
            for (int i = 0; i < items.size(); i++) {
                total = total + items.get(i).calculateSubtotal();
            }
            return total;
        }

        public int getTotalItems() {
            int totalQty = 0;
            for (int i = 0; i < items.size(); i++) {
                totalQty = totalQty + items.get(i).getQuantity();
            }
            return totalQty;
        }

        public void updateStatus(String newStatus) {
            if (newStatus == null) return;

            if (newStatus.equals("Pending") ||
                    newStatus.equals("Processing") ||
                    newStatus.equals("Shipped") ||
                    newStatus.equals("Delivered") ||
                    newStatus.equals("Cancelled")) {
                orderStatus = newStatus;
            } else {
                System.out.println("Invalid status: " + newStatus);
            }
        }

        public void printOrder() {
            System.out.println("Order ID: " + orderId);
            System.out.println("Customer Name: " + customerName);
            System.out.println("Order Date: " + orderDate);
            System.out.println("Order Status: " + orderStatus);

            System.out.println("----- Items -----");
            for (int i = 0; i < items.size(); i++) {
                System.out.println(items.get(i));
            }

            System.out.println("Total Quantity: " + getTotalItems());
            System.out.println("Order Total: $" + calculateTotal());
            System.out.println("-------------------------");
        }

        public Vector<OrderItem> getItems() {
            Vector<OrderItem> copy = new Vector<OrderItem>();
            for (int i = 0; i < items.size(); i++) {
                copy.add(items.get(i));
            }
            return copy;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getOrderDate() {
            return orderDate;
        }

        public void setOrderDate(String orderDate) {
            this.orderDate = orderDate;
        }

        public String getOrderStatus() {
            return orderStatus;
        }
    }


