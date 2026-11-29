class Main {

    public static void main(String[] args) {

        CustomerDAO dao = new CustomerDAO();

        // 1. Retrieve Customers From Database

        System.out.println("========== RETRIEVE CUSTOMERS ==========");

        dao.retrieveCustomers();

        // 2. Display Customers In Ascending Order

        dao.displaySortedCustomers();

        // 3. Search Customer

        System.out.println("\n========== SEARCH CUSTOMER ==========");

        dao.searchCustomer(103);

        // 4. Display First Customer

        System.out.println("\n========== FIRST CUSTOMER ==========");

        dao.displayFirstCustomer();

        // 5. Display Last Customer

        System.out.println("\n========== LAST CUSTOMER ==========");

        dao.displayLastCustomer();

        // 6. Update Phone Number

        System.out.println("\n========== UPDATE PHONE NUMBER ==========");

        dao.updatePhoneNumber(102, "9999988888");

        // Display Updated Customer

        dao.searchCustomer(102);

        // 7. Display All Customers Using entrySet()

        dao.displayAllCustomers();

        // 8. Display Total Customers

        System.out.println("\n========== TOTAL CUSTOMERS ==========");

        dao.displayTotalCustomers();
    }
}