
public class MenuItem {

    private String name;
    private double price;
    private String category;

    public MenuItem(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Category: " + category);
    }

    @Override
    public String toString() {
        return "MenuItem: " + name +
                ", Price: " + price +
                ", Category: " + category;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MenuItem)) return false;

        MenuItem other = (MenuItem) obj;

        return java.util.Objects.equals(name, other.name)
                && Double.compare(price, other.price) == 0
                && java.util.Objects.equals(category, other.category);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, price, category);
    }
}