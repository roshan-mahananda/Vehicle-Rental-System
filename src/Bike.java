public class Bike extends Vehicle{
    private int seats;
    private double mileage;

    public Bike(String model, int vehicleNumber, int seats, double mileage, double rentalAmount){
        super(model, vehicleNumber,rentalAmount);
        this.seats = seats;
        this.mileage = mileage;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    @Override
    public void displayVehicleDetails(){
        super.displayVehicleDetails();
        System.out.println("Seater : " + seats);
        System.out.printf("Mileage : %.1f km/l%n", mileage);
        System.out.printf("Rent Per Day : ₹%.2f%n", getRentalRate());
    }


    @Override
    public double calculateRent(int days){
        return super.calculateRent(days);
    }
}

