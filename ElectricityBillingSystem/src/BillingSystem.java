import java.util.ArrayList;
import java.util.Scanner;

public class BillingSystem {

    ArrayList<Customer> customers = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    ElectricityBill billCalculator = new ElectricityBill();

    // Add Customer
    public void addCustomer() {

        System.out.print("Enter Customer ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed : ");
        int units = sc.nextInt();

        customers.add(new Customer(id, name, units));

        System.out.println("Customer Added Successfully!");
    }

    // Generate Bill
    public void generateBill() {

        System.out.print("Enter Customer ID : ");
        int id = sc.nextInt();

        for (Customer c : customers) {

            if (c.getCustomerId() == id) {

                double bill =
                        billCalculator.calculateBill(
                                c.getUnitsConsumed());

                System.out.println("\n===== ELECTRICITY BILL =====");

                System.out.println("Customer ID : "
                        + c.getCustomerId());

                System.out.println("Customer Name : "
                        + c.getCustomerName());

                System.out.println("Units Consumed : "
                        + c.getUnitsConsumed());

                System.out.println("Total Bill : ₹"
                        + bill);

                System.out.println("----------------------------");

                return;
            }
        }

        System.out.println("Customer Not Found");
    }

    // View Customers
    public void viewCustomers() {

        if (customers.size() == 0) {

            System.out.println("No Customers Available");
            return;
        }

        for (Customer c : customers) {

            System.out.println("\nCustomer ID : "
                    + c.getCustomerId());

            System.out.println("Customer Name : "
                    + c.getCustomerName());

            System.out.println("Units Consumed : "
                    + c.getUnitsConsumed());

            System.out.println("----------------------------");
        }
    }
}