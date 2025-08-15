import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrganDonationSystem {
    private static List<Donor> donors = new ArrayList<>();
    private static List<Recipient> recipients = new ArrayList<>();
    private static List<Organ> organs = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n==== Organ Donation Tracking System ====");
            System.out.println("1. Add Donor");
            System.out.println("2. Add Recipient");
            System.out.println("3. Add Organ");
            System.out.println("4. Match Organ");
            System.out.println("5. View All Donors");
            System.out.println("6. View All Recipients");
            System.out.println("7. View All Organs");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter donor name: ");
                    String dName = sc.nextLine();
                    System.out.print("Enter blood type: ");
                    String dBlood = sc.nextLine();
                    System.out.print("Enter organ donated: ");
                    String organDonated = sc.nextLine();
                    donors.add(new Donor(dName, dBlood, organDonated));
                    System.out.println("Donor added successfully!");
                    break;

                case 2:
                    System.out.print("Enter recipient name: ");
                    String rName = sc.nextLine();
                    System.out.print("Enter blood type: ");
                    String rBlood = sc.nextLine();
                    System.out.print("Enter organ needed: ");
                    String organNeeded = sc.nextLine();
                    recipients.add(new Recipient(rName, rBlood, organNeeded));
                    System.out.println("Recipient added successfully!");
                    break;

                case 3:
                    System.out.print("Enter organ name: ");
                    String oName = sc.nextLine();
                    System.out.print("Enter blood type: ");
                    String oBlood = sc.nextLine();
                    System.out.print("Is available (true/false): ");
                    boolean available = sc.nextBoolean();
                    organs.add(new Organ(oName, oBlood, available));
                    System.out.println("Organ added successfully!");
                    break;

                case 4:
                    System.out.println("Matching organs with recipients...");
                    for (Recipient r : recipients) {
                        for (Organ o : organs) {
                            if (r.getOrganNeeded().equalsIgnoreCase(o.getOrganName()) &&
                                r.getBloodType().equalsIgnoreCase(o.getBloodType()) &&
                                o.isAvailable()) {
                                System.out.println("Match found for " + r.getName() + ": " + o.getOrganName());
                                o.setAvailable(false);
                            }
                        }
                    }
                    break;

                case 5:
                    donors.forEach(System.out::println);
                    break;

                case 6:
                    recipients.forEach(System.out::println);
                    break;

                case 7:
                    organs.forEach(System.out::println);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
