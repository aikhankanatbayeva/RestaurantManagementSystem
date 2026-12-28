
public class Restaurant {

    private String name;
    private String address;
    private double rating;

    public Restaurant(String name, String address, double rating) {
        this.name = name;
        this.address = address;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void displayInfo() {
        System.out.println("Restaurant: " + name);
        System.out.println("Address: " + address);
        System.out.println("Rating: " + rating);
    }

    @Override
    public String toString() {
        return "Restaurant: " + name +
                ", Address: " + address +
                ", Rating: " + rating;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Restaurant)) return false;

        Restaurant other = (Restaurant) obj;

        return java.util.Objects.equals(name, other.name)
                && java.util.Objects.equals(address, other.address)
                && Double.compare(rating, other.rating) == 0;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, address, rating);
    }
}