import java.sql.*;
import java.util.TreeMap;
import java.util.Map;

class CustomerDAO {

    TreeMap<Integer, Customer> customerMap = new TreeMap<>();

    // 1. Retrieve Customers From MySQL

    public void retrieveCustomers() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customers";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            customerMap.clear();

            while (rs.next()) {

                Customer c = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("city")
                );

                // Store Customer Object Using Customer ID

                customerMap.put(c.getCustomerId(), c);
            }

            System.out.println("Customers retrieved successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 2. Display Customers In Ascending Order

    public void displaySortedCustomers() {

        System.out.println("\n========== SORTED CUSTOMERS ==========");

        for (Customer c : customerMap.values()) {

            c.displayCustomer();
        }
    }

    // 3. Search Customer Using get()

    public void searchCustomer(int customerId) {

        Customer c = customerMap.get(customerId);

        if (c != null) {

            System.out.println("\nCustomer Found");

            c.displayCustomer();

        } else {

            System.out.println("Customer Not Found");
        }
    }

    // 4. Display First Customer Using firstKey()

    public void displayFirstCustomer() {

        if (!customerMap.isEmpty()) {

            int firstId = customerMap.firstKey();

            System.out.println("\nFirst Customer ID: " + firstId);

            customerMap.get(firstId).displayCustomer();

        } else {

            System.out.println("No Customers Available");
        }
    }

    // 5. Display Last Customer Using lastKey()

    public void displayLastCustomer() {

        if (!customerMap.isEmpty()) {

            int lastId = customerMap.lastKey();

            System.out.println("\nLast Customer ID: " + lastId);

            customerMap.get(lastId).displayCustomer();

        } else {

            System.out.println("No Customers Available");
        }
    }

    // 6. Update Phone Number In MySQL And TreeMap

    public void updatePhoneNumber(int customerId, String phoneNumber) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE customers SET phone_number = ? WHERE customer_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phoneNumber);
            ps.setInt(2, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Customer c = customerMap.get(customerId);

                if (c != null) {

                    c.setPhoneNumber(phoneNumber);
                }

                System.out.println("Customer phone number updated successfully");

            } else {

                System.out.println("Customer Not Found in Database");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 7. Display All Customers Using entrySet()

    public void displayAllCustomers() {

        System.out.println("\n========== ALL CUSTOMERS USING entrySet() ==========");

        for (Map.Entry<Integer, Customer> entry : customerMap.entrySet()) {

            System.out.println("Key: " + entry.getKey());

            Customer c = entry.getValue();

            c.displayCustomer();
        }
    }

    // 8. Display Total Number Of Customers

    public void displayTotalCustomers() {

        System.out.println("\nTotal Customers: " + customerMap.size());
    }
}