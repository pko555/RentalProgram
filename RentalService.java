import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private final MemberRegistry memberRegistry;
    private final Inventory inventory;
    private final List<Rental> rentals = new ArrayList<>();

    public RentalService(MemberRegistry memberRegistry, Inventory inventory) {
        this.memberRegistry = memberRegistry;
        this.inventory = inventory;
    }


    public boolean startRental(int memberId, int itemId, int days) {
        Member member = memberRegistry.getMemberById(memberId);
        Item item = inventory.getItemById(itemId);

        if (member == null || item == null) return false;
        if (!item.isAvailable()) return false;
        if (days < 1) days = 1;

        Rental rental = new Rental(member, item, days);
        rentals.add(rental);
        item.setAvailable(false);
        return true;
    }


    public boolean endRental(int memberId) {
        boolean endedAny = false;
        for (Rental rental : rentals) {
            if (rental.isActive() && rental.getMember().getId() == memberId) {
                rental.setActive(false);
                rental.getItem().setAvailable(true);
                endedAny = true;
            }
        }
        return endedAny;
    }


    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            if (!rental.isActive()) {
                total += calculateTotalRentCost(rental);
            }
        }
        return total;
    }


    private double calculateTotalRentCost(Rental rental) {
        int days = rental.getDays() <= 0 ? 1 : rental.getDays();
        double dailyPrice = rental.getItem().getDailyPrice();
        String status = rental.getMember().getStatus();

        PricePolicy pricePolicy = selectPricePolicy(status);
        return pricePolicy.calculatePrice(dailyPrice, days);
    }

    private PricePolicy selectPricePolicy(String status) {
        if (status == null) return new PricePolicy.Standard();
        String s = status.trim();
        if (s.equalsIgnoreCase("Student")) return new PricePolicy.Student();
        if (s.equalsIgnoreCase("Premium")) return new PricePolicy.Premium();
        return new PricePolicy.Standard();
    }
}
