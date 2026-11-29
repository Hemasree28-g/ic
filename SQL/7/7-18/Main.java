import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();
        HashSet<String> authors = new HashSet<>();

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library",
                "root",
                "root"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM books");

            while (rs.next()) {
                Book b = new Book(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("available_copies")
                );

                books.add(b);
                authors.add(b.getAuthor());
            }

            System.out.println("All Books:");

            for (Book b : books) {
                b.display();
            }

            System.out.println("\nUnique Authors:");

            for (String author : authors) {
                System.out.println(author);
            }

            System.out.println("\nEnter Book ID to search:");
            int searchId = sc.nextInt();

            boolean found = false;

            for (Book b : books) {
                if (b.getBookId() == searchId) {
                    b.display();
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Book not found");
            }

            sc.nextLine();

            System.out.println("\nEnter Category:");
            String category = sc.nextLine();

            System.out.println("\nBooks in " + category + " category:");

            for (Book b : books) {
                if (b.getCategory().equalsIgnoreCase(category)) {
                    b.display();
                }
            }

            System.out.println("\nEnter Book ID to update copies:");
            int updateId = sc.nextInt();

            System.out.println("Enter New Available Copies:");
            int copies = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET available_copies = ? WHERE book_id = ?"
            );

            ps.setInt(1, copies);
            ps.setInt(2, updateId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                for (Book b : books) {
                    if (b.getBookId() == updateId) {
                        b.setAvailableCopies(copies);
                        break;
                    }
                }

                System.out.println("Book updated successfully");
            } else {
                System.out.println("Book not found");
            }

            System.out.println("\nEnter Book ID to delete:");
            int deleteId = sc.nextInt();

            PreparedStatement ps2 = con.prepareStatement(
                "DELETE FROM books WHERE book_id = ?"
            );

            ps2.setInt(1, deleteId);

            int deleted = ps2.executeUpdate();

            if (deleted > 0) {
                books.removeIf(b -> b.getBookId() == deleteId);
                System.out.println("Book deleted successfully");
            } else {
                System.out.println("Book not found");
            }

            authors.clear();

            for (Book b : books) {
                authors.add(b.getAuthor());
            }

            System.out.println("\nFinal Book List:");

            for (Book b : books) {
                b.display();
            }

            System.out.println("\nFinal Unique Authors:");

            for (String author : authors) {
                System.out.println(author);
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}