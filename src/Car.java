import java.util.Objects;

public class Car extends Vehicle {
    private int seats;
    private String fuelType;
    private boolean isAutomatic;

    public Car(String model, int vehicleNumber, int seats,String fuelType, double rentAmount, boolean isAutomatic){
        super(model, vehicleNumber, rentAmount);
        this.seats = seats;
        this.fuelType = fuelType;
        this.isAutomatic = isAutomatic;
    }

    public int getSeats() {
        return seats;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public boolean isAutomatic() {
        return isAutomatic;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public void setAutomatic(boolean automatic) {
        isAutomatic = automatic;
    }

    @Override
    public void displayVehicleDetails(){
        super.displayVehicleDetails();
        System.out.println("Seater : " + seats);
        System.out.println("Fuel Type : " + fuelType);
        System.out.println("Transmission : " + (isAutomatic ? "Automatic" : "Manual"));
        System.out.println("Rent Per Day : ₹" + getRentalRate());
    }

    @Override
    public double calculateRent(int days){
        return super.calculateRent(days);
    }
}
