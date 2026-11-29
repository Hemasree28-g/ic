abstract class Vehicle {

    protected int vehicleId;
    protected String vehicleName;
    protected String vehicleType;
    protected double rentPerDay;
    protected String availability;

    Vehicle(int vehicleId, String vehicleName,
            String vehicleType, double rentPerDay,
            String availability) {

        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.rentPerDay = rentPerDay;
        this.availability = availability;
    }

    abstract double calculateRent(int days);

    void displayDetails() {

        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Vehicle Name: " + vehicleName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Availability: " + availability);
    }
}