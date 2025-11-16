public class Vehicle extends Item {
    private final String model;
    private final String fuelType;

    public Vehicle(int id, String name, String model, String fuelType, double dailyPrice) {
        super(id, name, dailyPrice);
        this.model = model;
        this.fuelType = fuelType;
    }

    public String getModel() {
        return model; }


    public String getFuelType() {
        return fuelType; }


    @Override
    public String getDetails() {

        return getId() + " " + getName() + " " + model + " " + fuelType + " " + getDailyPrice();
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
