class Bike extends Vehicle {

    Bike(int vehicleId, String vehicleName,
         double rentPerDay, String availability) {

        super(vehicleId, vehicleName, "Bike",
              rentPerDay, availability);
    }

    @Override
    double calculateRent(int days) {

        return rentPerDay * days;
    }
}