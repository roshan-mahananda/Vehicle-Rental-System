import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RentalSystem rentalSystem = new RentalSystem();
        CustomerManager customerManager = new CustomerManager();

        while (true) {
            System.out.println("\n=== Vehicle Rental System ===");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Display All Vehicles");
            System.out.println("3. Book Vehicle");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Remove Vehicle");
            System.out.println("6. Add Customer");
            System.out.println("7. Display All Customers");
            System.out.println("8. Remove Customer");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter vehicle number: ");
                    int vehicleNumber = sc.nextInt();
                    System.out.print("Enter seats: ");
                    int seats = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter fuel type: ");
                    String fuelType = sc.nextLine();
                    System.out.print("Enter rent per day: ");
                    double rent = sc.nextDouble();
                    System.out.print("Automatic? (true/false): ");
                    boolean isAuto = sc.nextBoolean();

                    Vehicle car = new Car(model, vehicleNumber, seats, fuelType, rent, isAuto);
                    rentalSystem.addVehicle(car);

                }
                case 2 -> rentalSystem.displayAllVehicle();

                case 3 -> {
                    System.out.print("Enter model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter vehicle number: ");
                    int number = sc.nextInt();
                    System.out.println("Enter days : ");
                    int days = Integer.parseInt(sc.nextLine());
                    rentalSystem.calculateVehicleRent(model,number,days);
                    System.out.println("Want to proceed for booking ? (Yes/No)");
                    String ans = sc.nextLine();
                    if(ans.equalsIgnoreCase("yes")){
                        rentalSystem.bookVehicle(model,number);
                    } else System.out.println("Thanks for visiting.");
                }
                case 4 -> {
                    System.out.print("Enter model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter vehicle number: ");
                    int number = sc.nextInt();
                    rentalSystem.cancelBooking(model, number);
                }
                case 5 -> {
                    System.out.print("Enter vehicle number: ");
                    int number = sc.nextInt();
                    rentalSystem.removeVehicle(number);
                }
                case 6 -> {
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter mobile number: ");
                    String mobile = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    try {
                        Customer customer = new Customer(name, mobile, email);
                        customerManager.addCustomer(customer);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 7 -> customerManager.displayAllCustomers();

                case 8 -> {
                    System.out.print("Enter customer ID: ");
                    int id = sc.nextInt();
                    if (customerManager.removeCustomer(id)) {
                        System.out.println("Customer removed successfully.");
                    } else {
                        System.out.println("Customer not found.");
                    }
                }
                case 0 -> {
                    System.out.println("Exiting system...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
