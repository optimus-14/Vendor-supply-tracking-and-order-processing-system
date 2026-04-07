import java.util.Scanner;

class VendorSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String vendorName;
        String itemName;
        int quantity;
        double price, total = 0;

        int choice;

        System.out.println("===== Vendor Supply Tracking and Order Processing System =====");

        // Vendor Details
        System.out.print("Enter Vendor Name: ");
        vendorName = sc.nextLine();

        System.out.println("Vendor " + vendorName + " added successfully.\n");

        do {
            // Menu
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Supply Item");
            System.out.println("2. Place Order");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    // Supply Tracking
                    System.out.print("Enter Item Name: ");
                    itemName = sc.nextLine();

                    System.out.print("Enter Quantity Supplied: ");
                    quantity = sc.nextInt();

                    System.out.print("Enter Price per Item: ");
                    price = sc.nextDouble();

                    System.out.println("Supply recorded successfully!");
                    break;

                case 2:
                    // Order Processing
                    total = 0;

                    char more;
                    do {
                        System.out.print("Enter Item Name: ");
                        itemName = sc.next();

                        System.out.print("Enter Quantity: ");
                        quantity = sc.nextInt();

                        System.out.print("Enter Price: ");
                        price = sc.nextDouble();

                        double itemTotal = quantity * price;
                        total += itemTotal;

                        System.out.print("Add another item? (y/n): ");
                        more = sc.next().charAt(0);

                    } while (more == 'y' || more == 'Y');

                    // Bill Output
                    System.out.println("\n------ ORDER SUMMARY ------");
                    System.out.println("Vendor: " + vendorName);
                    System.out.println("Total Amount: " + total);
                    System.out.println("Order processed successfully!");
                    break;

                case 3:
                    System.out.println("Exiting system... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}