abstract class Insurance {
    private int policyId;
    private String customerName;
    private double insuranceAmount;
    Insurance(int policyId, String customerName, double insuranceAmount) {
        this.policyId = policyId;
        this.customerName = customerName;
        this.insuranceAmount = insuranceAmount;
    }
    public int getPolicyId() {
        return policyId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public double getInsuranceAmount() {
        return insuranceAmount;
    }
    abstract double calculatePremium();
    void displayReport() {

        System.out.println("Policy ID: " + policyId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Insurance Amount: " + insuranceAmount);
        System.out.println("Premium Amount: " + calculatePremium());
    }
}
class CarInsurance extends Insurance {

    private int carAge;
    CarInsurance(int policyId, String customerName,
                 double insuranceAmount, int carAge) {
        super(policyId, customerName, insuranceAmount);

        this.carAge = carAge;
    }
    @Override
    double calculatePremium() {

        double premium = getInsuranceAmount() * 0.05;

        if (carAge > 5) {
            premium = premium + 2000;
        }

        return premium;
    }

    void displayCarInsurance() {

        System.out.println("\n===== CAR INSURANCE =====");

        displayReport();

        System.out.println("Car Age: " + carAge + " Years");
    }
}
class BikeInsurance extends Insurance {

    private int bikeCC;
    BikeInsurance(int policyId, String customerName,
                  double insuranceAmount, int bikeCC) {

        super(policyId, customerName, insuranceAmount);

        this.bikeCC = bikeCC;
    }
    @Override
    double calculatePremium() {

        double premium = getInsuranceAmount() * 0.03;

        if (bikeCC > 150) {
            premium = premium + 1000;
        }

        return premium;
    }

    void displayBikeInsurance() {

        System.out.println("\n===== BIKE INSURANCE =====");

        displayReport();

        System.out.println("Bike CC: " + bikeCC);
    }
}
class HealthInsurance extends Insurance {

    private int customerAge;

    // Constructor
    HealthInsurance(int policyId, String customerName,
                    double insuranceAmount, int customerAge) {

        super(policyId, customerName, insuranceAmount);

        this.customerAge = customerAge;
    }
    @Override
    double calculatePremium() {

        double premium = getInsuranceAmount() * 0.04;

        if (customerAge > 50) {
            premium = premium + 3000;
        }

        return premium;
    }

    void displayHealthInsurance() {

        System.out.println("\n===== HEALTH INSURANCE =====");

        displayReport();

        System.out.println("Customer Age: " + customerAge);
    }
}
public class Pre {

    public static void main(String[] args) {
        Insurance i1 = new CarInsurance(
                101, "Hema", 500000, 7
        );

        Insurance i2 = new BikeInsurance(
                102, "Ravi", 200000, 200
        );

        Insurance i3 = new HealthInsurance(
                103, "Priya", 1000000, 55
        );
        Insurance[] policies = {i1, i2, i3};
        for (Insurance insurance : policies) {

            insurance.displayReport();
        }
    }
}