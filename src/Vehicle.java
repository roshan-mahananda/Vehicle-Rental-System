public class Vehicle {
    private String model;
    private int vehicleNumber;
    private double rentalRate;
    private boolean isAvailable;
    private double seasonalDiscount;

    public Vehicle(String model, int vehicleNumber, double rentalRate) {
        this.model = model;
        this.vehicleNumber = vehicleNumber;
        this.rentalRate = rentalRate;
        this.isAvailable = true;
        this.seasonalDiscount = 0;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(int vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public double getRentalRate() {
        return rentalRate;
    }

    public void setRentalRate(double rentalRate) {
        this.rentalRate = rentalRate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getSeasonalDiscount() {
        return seasonalDiscount;
    }

    // Setting seasonal discount

    public void setSeasonalDiscount(double seasonalDiscount) {
        if(seasonalDiscount < rentalRate) {
            this.seasonalDiscount = seasonalDiscount;
        }
    }

    // Displaying vehicle details
    public void displayVehicleDetails(){
        System.out.println("Model : " + model);
        System.out.println("Vehicle Number : " + vehicleNumber);
    }

    //Calculating rent

    public double calculateRent(int days){
        double totalAmount;

        if(validateAmount(rentalRate) && validateDays(days)){
            return totalAmount = days * (rentalRate - seasonalDiscount);
        }
        return 0;
    }

    //Validating Amount

    public boolean validateAmount(double rentalRate){
        return rentalRate > 0;
    }

    // Validating days

    public boolean validateDays(int days){
        return days > 0;
    }
}
