class Car extends Vehicle {

    Car(int vehicleId, String vehicleName,
        double rentPerDay, String availability) {

        super(vehicleId, vehicleName, "Car",
              rentPerDay, availability);
    }

    @Override
    double calculateRent(int days) {

        return rentPerDay * days;
    }
}