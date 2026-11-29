class Main {

    public static void main(String[] args) {

        VehicleDAO dao = new VehicleDAO();


        Vehicle v1 = new Car(101, "Swift", 2000, "Available");

        Vehicle v2 = new Bike(102, "Honda", 800, "Available");

        Vehicle v3 = new Truck(103, "Tata Truck", 5000, "Available");

        System.out.println("========== INSERT VEHICLES ==========");

        dao.insertVehicle(v1);
        dao.insertVehicle(v2);
        dao.insertVehicle(v3);


        System.out.println("\n========== AVAILABLE VEHICLES ==========");

        dao.displayAvailableVehicles();

        

        System.out.println("\n========== SEARCH VEHICLE ==========");

        dao.searchVehicle(101);


        System.out.println("\n========== RENT VEHICLE ==========");

        dao.updateAvailability(101);

       

        System.out.println("\n========== RENTAL CHARGES ==========");

        int days = 3;

        Vehicle[] vehicles = {v1, v2, v3};

        for (Vehicle v : vehicles) {

            System.out.println("\nVehicle: " + v.vehicleName);

            System.out.println("Vehicle Type: " + v.vehicleType);

            System.out.println("Rental Days: " + days);

            System.out.println("Total Rent: Rs. " +
                               v.calculateRent(days));
        }


        System.out.println("\n========== DELETE VEHICLE ==========");

        dao.deleteVehicle(103);
    }
}