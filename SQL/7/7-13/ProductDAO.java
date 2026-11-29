import java.sql.*;
import java.util.HashSet;

class ProductDAO {

    HashSet<String> categorySet = new HashSet<>();

    // 1. Retrieve Products From MySQL

    public void retrieveProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            categorySet.clear();

            while (rs.next()) {

                Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price")
                );

                // Add category into HashSet

                categorySet.add(p.getCategory());
            }

            System.out.println("Products retrieved successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 2. Display Unique Categories

    public void displayCategories() {

        System.out.println("\n========== UNIQUE CATEGORIES ==========");

        for (String category : categorySet) {

            System.out.println(category);
        }
    }

    // 3. Search Category Using contains()

    public void searchCategory(String category) {

        if (categorySet.contains(category)) {

            System.out.println(category + " category exists");

        } else {

            System.out.println(category + " category does not exist");
        }
    }

    // 4. Add New Category Using add()

    public void addCategory(String category) {

        boolean added = categorySet.add(category);

        if (added) {

            System.out.println(category + " category added successfully");

        } else {

            System.out.println(category + " category already exists");
        }
    }

    // 5. Remove Category Using remove()

    public void removeCategory(String category) {

        boolean removed = categorySet.remove(category);

        if (removed) {

            System.out.println(category + " category removed successfully");

        } else {

            System.out.println(category + " category not found");
        }
    }

    // 6. Display Total Unique Categories Using size()

    public void displayTotalCategories() {

        System.out.println("\nTotal Unique Categories: " + categorySet.size());
    }
}