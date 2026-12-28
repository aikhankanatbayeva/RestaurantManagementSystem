public class AdvanceOrder extends Order {

    private String reservationTime;

    public AdvanceOrder(int orderId, MenuItem item,
                        int quantity, String status,
                        String reservationTime) {
        super(orderId, item, quantity, status);
        this.reservationTime = reservationTime;
    }

    public String getReservationTime() {
        return reservationTime;
    }

    public void setReservationTime(String reservationTime) {
        this.reservationTime = reservationTime;
    }

    @Override
    public String toString() {
        return "Advance Order: " + getOrderId()
                + ", Reservation Time: " + reservationTime
                + ", Total: " + calculateTotal();
    }
}