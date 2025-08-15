# 🚗 Vehicle Rental System (Java OOP Project)

A **CLI-based Vehicle Rental Management System** built with **Java OOP principles**.  
This project allows users to **add, book, cancel, and remove vehicles**, as well as manage customer records.

---

## 📌 Features

### Vehicle Management
- Add new vehicles (currently supports **Car** class, extendable to Bikes, Trucks, etc.)
- Display all available vehicles
- Book a vehicle
- Cancel a booking
- Remove a vehicle from the system

### Customer Management
- Add new customers
- Display all registered customers
- Remove customers by ID
- Email validation for customer registration

---

## 🛠 Tech Stack
- **Language:** Java 17+
- **Concepts Used:**
    - Encapsulation
    - Inheritance
    - Method Overriding
    - Polymorphism
    - Exception Handling

---

## 📂 Project Structure

📦 VehicleRentalSystem\
┣ 📜 Main.java # CLI entry point\
┣ 📜 Vehicle.java # Abstract base class\
┣ 📜 Car.java # Car subclass\
┣ 📜 RentalSystem.java # Vehicle management\
┣ 📜 Customer.java # Customer entity class\
┣ 📜 CustomerManager.java # Customer management\
┗ 📜 README.md # Project documentation\

📸 Sample Output

=== Vehicle Rental System ===
1. Add Vehicle
2. Display All Vehicles
3. Book Vehicle
4. Cancel Booking
5. Remove Vehicle
6. Add Customer
7. Display All Customers
8. Remove Customer
0. Exit
   Choose an option:

# 💡 Future Improvements
1. Add more vehicle types
2. Persistent storage (database or file)
3. GUI interface
4. Online booking feature with payment gateway integration

# 🧑‍💻 Author

Roshan Mahananda\
📧 rmahananda51@gmail.com\
💼 https://www.linkedin.com/in/roshan-250531243