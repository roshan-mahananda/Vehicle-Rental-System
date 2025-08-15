import java.util.ArrayList;
import java.util.List;

public class RentalSystem {
    private final List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        if(isDuplicateVehicle(vehicle.getModel(),vehicle.getVehicleNumber())){
            System.out.println("Duplicate Vehicle, can not add.");
            return;
        }
        vehicles.add(vehicle);
        System.out.println(vehicle.getClass().getSimpleName() + " successfully added.");
    }

    public void removeVehicle(int vehicleNumber) {
        boolean removed = vehicles.removeIf(vehicle -> vehicle.getVehicleNumber() == vehicleNumber);
        if (removed) {
            System.out.println("Vehicle Removed Successfully.");
        } else System.out.println("Vehicle Number doesn't exist.");
    }

    public void bookVehicle(String model, int vehicleNumber) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getModel().equalsIgnoreCase(model) && vehicle.getVehicleNumber() == vehicleNumber) {
                if (vehicle.isAvailable()) {
                    vehicle.setAvailable(false);
                    System.out.println(vehicle.getClass().getSimpleName() + " Booked Successfully.");
                } else System.out.println("Vehicle is already booked.");
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }

    public void cancelBooking(String model, int vehicleNumber) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getModel().equalsIgnoreCase(model) && vehicle.getVehicleNumber() == vehicleNumber) {
                if (!vehicle.isAvailable()) {
                    vehicle.setAvailable(true);
                    System.out.println("Booking Cancelled Successfully.");
                } else System.out.println("Booking Not Found.");
                return;
            }
        }
        System.out.println("Vehicle Not Found");
    }

    public void displayAllVehicle() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles available.");
            return;
        }
        for (Vehicle vehicle : vehicles) {
            vehicle.displayVehicleDetails();
            System.out.println("_________________________");
        }
    }

    public boolean isDuplicateVehicle(String model, int vehicleNumber) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getModel().equalsIgnoreCase(model) && vehicle.getVehicleNumber() == vehicleNumber) {
                return true;
            }
        }
        return false;
    }

    public void calculateVehicleRent(String model, int vehicleNumber, int days) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getModel().equalsIgnoreCase(model) && vehicle.getVehicleNumber() == vehicleNumber) {
                double rent = vehicle.calculateRent(days);
                System.out.printf("Total Rent for %d days: ₹%.2f%n", days, rent);
                return;
            }
        }
        System.out.println("Vehicle Not Found.");
    }
}