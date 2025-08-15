public class Customer {
    private static int ids= 1000;
    private final int customerID;
    private String customerName;
    private String customerMobileNumber;
    private String customerEmail;


    public Customer(String customerName, String customerMobileNumber, String customerEmail) {
        this.customerName = customerName;
        this.customerMobileNumber = customerMobileNumber;
        this.customerEmail = customerEmail;
        this.customerID = ++ids;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerMobileNumber() {
        return customerMobileNumber;
    }

    public void setCustomerMobileNumber(String customerMobileNumber) {
        this.customerMobileNumber = customerMobileNumber;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public static int getIds() {
        return ids;
    }

    public static void setIds(int ids) {
        Customer.ids = ids;
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerEmail(String customerEmail) {
        if(customerEmail.contains("@") && customerEmail.contains(".")){
            this.customerEmail = customerEmail;
        }else
            throw new IllegalArgumentException("Invalid Email Id.");
    }

    public void displayDetails(){
        System.out.println(this);
    }
    public boolean isCustomerExists(int id){
        return this.customerID == id;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerID +
                "\nName: " + customerName +
                "\nMobile: " + customerMobileNumber +
                "\nEmail: " + customerEmail;
    }
}
