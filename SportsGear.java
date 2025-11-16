public class SportsGear extends Item {
    private final String brand;
    private final String size;

    public SportsGear(int id, String name, String brand, String size, double dailyPrice) {
        super(id, name, dailyPrice);
        this.brand = brand;
        this.size = size;
    }

    @Override
    public String getDetails() {

        return getId() + " " + getName() + " " + brand + " " + size + " " + getDailyPrice();
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
