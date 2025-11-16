public abstract class Item {
    private final int id;
    private final String name;
    private final double dailyPrice;
    private boolean available = true;

    public Item(int id, String name, double dailyPrice) {
        this.id = id;
        this.name = name;
        this.dailyPrice = dailyPrice;
    }

    public int getId() {
        return id; }


    public String getName() {
        return name; }


    public double getDailyPrice() {
        return dailyPrice; }


    public boolean isAvailable() {
        return available; }


    public void setAvailable(boolean available) {
        this.available = available; }



    public abstract String getDetails();
}
