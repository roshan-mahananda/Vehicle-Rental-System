public class Truck extends Vehicle{
    private double maxLoad;

    public Truck(String model, int vehicleNumber, double maxLoad, double rentAmount){
        super(model, vehicleNumber, rentAmount);
        this.maxLoad = maxLoad;
    }

    public double getMaxLoad() {
        return maxLoad;
    }

    public void setMaxLoad(double maxLoad) {
        this.maxLoad = maxLoad;
    }

    @Override
    public void displayVehicleDetails(){
        super.displayVehicleDetails();
        System.out.printf("Max. Load : %.2f tons%n", maxLoad);
        System.out.printf("Rent Per Day : ₹%.2f%n", getRentalRate());
    }


    @Override
    public double calculateRent(int days){
        return super.calculateRent(days);
    }
}
