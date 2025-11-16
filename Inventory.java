import java.util.ArrayList;
import java.util.List;

public final class Inventory {
    private final List<Item> items = new ArrayList<>();

    public Inventory() {

        items.add(new Vehicle(1, "Golfbil ", "Vit ", "El ", 120));
        items.add(new Vehicle(2, "Golfbil ", "Svart ", "El ", 120));
        items.add(new Vehicle(3, "Golfbil ", "Rosa ", "El ", 120));


        items.add(new SportsGear(4, "T-shirt ",      "Nike ",   "M ",       50));
        items.add(new SportsGear(5, "T-shirt ",      "Adidas ", "L ",       50));
        items.add(new SportsGear(6, "Golfhandskar ", "Nike ",   "OneSize ", 40));
        items.add(new SportsGear(7, "Golfhandskar ", "Nike ",   "OneSize ", 40));
    }

    public List<Item> getAllItems() {
        return new ArrayList<>(items);
    }

    public Item getItemById(int id) {
        for (Item item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }
}
