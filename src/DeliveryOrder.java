public class DeliveryOrder extends Order {

    private String deliveryAddress;
    private double deliveryFee;

    public DeliveryOrder(int orderId, MenuItem item,
                         int quantity, String status,
                         String deliveryAddress, double deliveryFee) {
        super(orderId, item, quantity, status);
        this.deliveryAddress = deliveryAddress;
        this.deliveryFee = deliveryFee;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    @Override
    public double calculateTotal() {
        return super.calculateTotal() + deliveryFee;
    }

    @Override
    public String toString() {
        return "Delivery Order: " + getOrderId()
                + ", Address: " + deliveryAddress
                + ", Total: " + calculateTotal();
    }
}