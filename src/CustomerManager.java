import java.util.ArrayList;
import java.util.List;

public class CustomerManager {
    private final List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {
        if (isDuplicateCustomer(customer.getCustomerID())) {
            System.out.println("Duplicate Customer, cannot add.");
            return;
        }
        customers.add(customer);
        System.out.println("Customer successfully added.");
    }

    public boolean removeCustomer(int customerID){
        return customers.removeIf(customer -> customer.getCustomerID() == customerID);
    }

    public boolean isDuplicateCustomer(int customerID) {
        for (Customer customer : customers) {
            if (customer.getCustomerID() == customerID) {
                return true;
            }
        }
        return false;
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer customer : customers) {
            customer.displayDetails();
            System.out.println("_________________________");
        }
    }

    public Customer findCustomerById(int customerID) {
        for (Customer customer : customers) {
            if (customer.getCustomerID() == customerID) {
                return customer;
            }
        }
        return null;
    }
}
