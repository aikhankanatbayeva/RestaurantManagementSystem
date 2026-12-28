public class Reservation {
    private Customer customer;
    private String date;
    private String time;
    private int tableNumber;

    public Reservation(Customer customer, String date,
                       String time, int tableNumber) {
        this.customer = customer;
        this.date = date;
        this.time = time;
        this.tableNumber = tableNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    @Override
    public String toString() {
        return "Reservation: " + customer.getName()
                + ", Date: " + date
                + ", Time: " + time
                + ", Table: " + tableNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Reservation)) return false;

        Reservation other = (Reservation) obj;
        return tableNumber == other.tableNumber
                && date.equals(other.date)
                && time.equals(other.time);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(date, time, tableNumber);
    }
}