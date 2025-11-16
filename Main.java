import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MemberRegistry memberRegistry = new MemberRegistry();
        Inventory inventory = new Inventory();
        MembershipService membershipService = new MembershipService(memberRegistry);
        RentalService rentalService = new RentalService(memberRegistry, inventory);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Meny ---");
            System.out.println("1) Lägg till medlem");
            System.out.println("2) Sök medlem");
            System.out.println("3) Ändra medlem");
            System.out.println("4) Lista items");
            System.out.println("5) Boka uthyrning");
            System.out.println("6) Avsluta uthyrning");
            System.out.println("7) Summera intäkter");
            System.out.println("9) Avsluta");
            System.out.print("Val: ");

            String choiceText = scanner.nextLine().trim();
            int choice = (choiceText.isEmpty() ? -1 : Integer.parseInt(choiceText));

            if (choice == 1) {
                System.out.print("Namn: ");
                String name = scanner.nextLine();
                System.out.print("Status (Standard/Student/Premium): ");
                String status = scanner.nextLine();
                Member created = membershipService.addMember(name, status);
                System.out.println("Medlem tillagd: " + created);

            } else if (choice == 2) {
                System.out.print("Sök id: ");
                int id = Integer.parseInt(scanner.nextLine().trim());
                Member member = membershipService.getMemberById(id);
                System.out.println(member == null ? "Hittades ej." : member);

            } else if (choice == 3) {
                System.out.print("Id: ");
                int id = Integer.parseInt(scanner.nextLine().trim());
                Member member = membershipService.getMemberById(id);
                if (member == null) {
                    System.out.println("Hittades ej.");
                } else {
                    System.out.println("1) Ändra namn");
                    System.out.println("2) Ändra status");
                    System.out.print("Val (1-2): ");
                    int sub = Integer.parseInt(scanner.nextLine().trim());

                    if (sub == 1) {
                        System.out.print("Nytt namn: ");
                        String newName = scanner.nextLine();
                        System.out.println(membershipService.updateName(id, newName) ? "Uppdaterat." : "Misslyckades.");
                    } else if (sub == 2) {
                        System.out.print("Ny status: ");
                        String newStatus = scanner.nextLine();
                        System.out.println(membershipService.updateStatus(id, newStatus) ? "Uppdaterat." : "Misslyckades.");
                    } else {
                        System.out.println("Ogiltigt val.");
                    }
                }

            } else if (choice == 4) {
                System.out.println("Alla items:");
                for (Item item : inventory.getAllItems()) {
                    String state = item.isAvailable() ? "ledig" : "uthyrd";

                    System.out.println(" - " + item.getDetails() + " (" + state + ")");
                }

            } else if (choice == 5) {
                System.out.print("Member id: ");
                int memberId = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Item id: ");
                int itemId = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Antal dagar: ");
                int days = Integer.parseInt(scanner.nextLine().trim());

                boolean ok = rentalService.startRental(memberId, itemId, days);
                System.out.println(ok ? "Uthyrning startad." : "Bokning misslyckades.");

            } else if (choice == 6) {
                System.out.print("Member id (att avsluta för): ");
                int memberId = Integer.parseInt(scanner.nextLine().trim());
                boolean ok = rentalService.endRental(memberId);
                System.out.println(ok ? "Uthyrning avslutad." : "Ingen aktiv uthyrning hittades.");

            } else if (choice == 7) {
                System.out.println("Totala intäkter: " + rentalService.calculateTotalRevenue());

            } else if (choice == 9) {
                running = false;

            } else {
                System.out.println("Fel val.");
            }
        }

        scanner.close();
        System.out.println("Hejdå!");
    }
}
