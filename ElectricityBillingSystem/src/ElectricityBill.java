public class ElectricityBill {

    // Calculate Bill
    public double calculateBill(int units) {

        double bill;

        if (units <= 100) {

            bill = units * 5;

        } else if (units <= 300) {

            bill = (100 * 5) + ((units - 100) * 7);

        } else {

            bill = (100 * 5)
                    + (200 * 7)
                    + ((units - 300) * 10);
        }

        // Additional fixed charge
        bill += 100;

        return bill;
    }
}