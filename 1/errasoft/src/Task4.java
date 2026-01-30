import java.util.Scanner;

class CustomerOrder {
    private int orderId;
    private String customer;
    private String orderDate;

    CustomerOrder() {
        this.orderId = 0;
        this.customer = "unknown";
        this.orderDate = "empty";
    }

    void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    void setCustomer(String customer) {
        this.customer = customer;
    }

    void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    int getOrderId() {
        return orderId;
    }

    String getCustomer() {
        return customer;
    }

    String getOrderDate() {
        return orderDate;
    }

    public String toString() {
        return "Order ID: " + orderId + " | Customer: " + customer + " | Date: " + orderDate;
    }
}

class OnlineOrder extends CustomerOrder {
    private String address;
    private String trackingNumber;
    private String status;

    OnlineOrder() {
        super();
        this.address = "empty";
        this.trackingNumber = "none";
        this.status = "Preparing";
    }

    void setAddress(String address) {
        this.address = address;
    }

    void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    void updateStatus(String status) {
        this.status = status;
    }

    int calculateDeliveryTime() {
        if (address.equals("Cairo")) {
            return 2;
        } else {
            return 5;
        }
    }

    public String toString() {
        return super.toString() + " | Address: " + address + " | Tracking: " + trackingNumber + " | Status: " + status + " | Delivery Time: " + calculateDeliveryTime();
    }
}

public class Task4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        OnlineOrder order = new OnlineOrder();

        System.out.println("Enter order id");
        order.setOrderId(input.nextInt());

        System.out.println("Enter customer name");
        order.setCustomer(input.next());

        System.out.println("Enter order date");
        order.setOrderDate(input.next());

        System.out.println("Enter delivery address");
        order.setAddress(input.next());

        System.out.println("Enter tracking number");
        order.setTrackingNumber(input.next());

        System.out.println(order);

        System.out.println("Enter new status");
        order.updateStatus(input.next());

        System.out.println(order);
    }
}
