import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {

        // Restaurant
        Restaurant restaurant = new Restaurant(
                "Food House", "Astana", 5
        );

        // Menu items
        MenuItem pizza = new MenuItem("Pizza", 3500, "Main");
        MenuItem burger = new MenuItem("Burger", 2500, "Main");
        MenuItem salad = new MenuItem("Salad", 1500, "Starter");

        // Customer
        Customer customer = new Customer(
                "Aikhan", "87771234567"
        );

        // Reservation
        Reservation reservation = new Reservation(
                customer, "2026-12-30", "19:00", 5
        );

        // Advance food order
        AdvanceOrder advanceOrder = new AdvanceOrder(
                101, pizza, 2, "Confirmed", "19:00"
        );

        // Delivery order
        DeliveryOrder deliveryOrder = new DeliveryOrder(
                102, burger, 3, "Pending",
                "Astana, Main Street 10", 1000
        );

        // Data pool
        ArrayList<MenuItem> menu = new ArrayList<>();
        menu.add(pizza);
        menu.add(burger);
        menu.add(salad);

        // Display information
        System.out.println(restaurant.getName());
        System.out.println(customer);
        System.out.println(reservation);
        System.out.println(advanceOrder);
        System.out.println(deliveryOrder);

        // Search by name
        System.out.println("\nSearching for Pizza:");
        for (MenuItem item : menu) {
            if (item.getName().equalsIgnoreCase("Pizza")) {
                System.out.println(item.getName());
            }
        }

        // Filter by category
        System.out.println("\nMain category:");
        for (MenuItem item : menu) {
            if (item.getCategory().equalsIgnoreCase("Main")) {
                System.out.println(item.getName());
            }
        }

        // Sort by price
        menu.sort(Comparator.comparingDouble(MenuItem::getPrice));

        System.out.println("\nMenu sorted by price:");
        for (MenuItem item : menu) {
            System.out.println(item.getName() + " - " + item.getPrice());
        }

        // Polymorphism
        Order[] orders = {advanceOrder, deliveryOrder};

        System.out.println("\nOrder totals:");
        for (Order order : orders) {
            System.out.println(order.calculateTotal());
        }

// Testing equals() and hashCode()

        MenuItem pizza2 = new MenuItem("Pizza", 3500, "Main");

        System.out.println("\nTesting equals():");
        System.out.println("Are pizzas equal? " + pizza.equals(pizza2));

        System.out.println("\nTesting hashCode():");
        System.out.println("Pizza 1 hashCode: " + pizza.hashCode());
        System.out.println("Pizza 2 hashCode: " + pizza2.hashCode());
    }
}