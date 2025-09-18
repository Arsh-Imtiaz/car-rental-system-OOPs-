import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create some cars
        Car[] cars = new Car[3];
        cars[0] = new Car("Civic", "Honda", "C1", 2020, 50.0, true);
        cars[1] = new Car("Corolla", "Toyota", "C2", 2021, 55.0, true);
        cars[2] = new Car("Model 3", "Tesla", "C3", 2022, 80.0, true);

        while (true) {
            System.out.println("\n=== Car Rental System ===");
            System.out.println("1. Show Available Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Cars:");
                    for (Car car : cars) {
                        if (car.isAvailable) {
                            System.out.println(car.car_id + " - " + car.car_name + " (" + car.car_brand + ")");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Car ID to rent: ");
                    String rentId = sc.nextLine();
                    System.out.print("Enter your name: ");
                    String custName = sc.nextLine();
                    System.out.print("Enter number of days: ");
                    int days = sc.nextInt();

                    for (Car car : cars) {
                        if (car.car_id.equals(rentId) && car.isAvailable) {
                            Customer cust = new Customer(custName);
                            Rental rental = new Rental(car, cust, days);
                            car.rentCar();
                            System.out.println("Car rented to " + custName +
                                    " for " + days + " days.");
                            System.out.println("Total Price = $" + car.calcPrice(days));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Car ID to return: ");
                    String returnId = sc.nextLine();
                    for (Car car : cars) {
                        if (car.car_id.equals(returnId) && !car.isAvailable) {
                            car.returnCar();
                            System.out.println("Car " + car.car_name + " returned successfully!");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

class Car {
    String car_name;
    String car_brand;
    String car_id;
    int model_year;
    double base_price;
    boolean isAvailable;

    Car(String car_name, String car_brand, String car_id, int model_year,
        double base_price, boolean isAvailable) {
        this.car_name = car_name;
        this.car_brand = car_brand;
        this.car_id = car_id;
        this.model_year = model_year;
        this.base_price = base_price;
        this.isAvailable = isAvailable;
    }

    double calcPrice(int days) {
        return base_price * days;
    }

    void rentCar() {
        isAvailable = false;
    }

    void returnCar() {
        isAvailable = true;
    }
}

class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}

class Rental {
    Car car;
    Customer customer;
    int days;

    Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }
}
