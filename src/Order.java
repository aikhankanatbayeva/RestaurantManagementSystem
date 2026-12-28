
public class Order {

    private int orderId;
    private MenuItem item;
    private int quantity;
    private String status;

    public Order(int orderId, MenuItem item, int quantity, String status) {
        this.orderId = orderId;
        this.item = item;
        this.quantity = quantity;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public MenuItem getItem() {
        return item;
    }

    public void setItem(MenuItem item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double calculateTotal() {
        return item.getPrice() * quantity;
    }

    public void displayInfo() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Item: " + item.getName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Status: " + status);
        System.out.println("Total: " + calculateTotal());
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
                ", Item: " + item.getName() +
                ", Quantity: " + quantity +
                ", Status: " + status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Order)) return false;

        Order other = (Order) obj;

        return orderId == other.orderId;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(orderId);
    }
}