public class Patron {

    // Variables used to store patron information
    private int id;
    private String name;
    private String address;
    private double overdueFine;

    // Constructor
    public Patron(int id, String name, String address, double overdueFine) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.overdueFine = overdueFine;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getOverdueFine() {
        return overdueFine;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setOverdueFine(double overdueFine) {
        this.overdueFine = overdueFine;
    }

    // Displays patron information
    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Address: " + address +
                ", Fine: $" + overdueFine;
    }
}
