class Truck extends Vehicle {

    Truck(int vehicleId, String vehicleName,
          double rentPerDay, String availability) {

        super(vehicleId, vehicleName, "Truck",
              rentPerDay, availability);
    }

    @Override
    double calculateRent(int days) {

        return (rentPerDay * days) + 500;
    }
}