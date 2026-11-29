import java.sql.*;

class LibraryDAO {

    // 1. Insert Book
    void addBook(Book b) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO books VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, b.bookId);
            ps.setString(2, b.bookName);
            ps.setString(3, b.author);
            ps.setInt(4, b.availableCopies);

            ps.executeUpdate();

            System.out.println("Book Added Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 2. Display All Books
    void displayBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM books";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));

                System.out.println("-----------------------");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 3. Register Member
    void registerMember(LibraryMember m) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO members VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, m.memberId);
            ps.setString(2, m.memberName);

            if (m instanceof StudentMember) {
                ps.setString(3, "Student");
            } else {
                ps.setString(3, "Faculty");
            }

            ps.executeUpdate();

            System.out.println("Member Registered Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 4. Search Book By ID
    void searchBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM books WHERE bookId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Book Found");

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));

            } else {

                System.out.println("Book Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    void issueBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ? AND availableCopies > 0";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Issued Successfully");
            } else {
                System.out.println("Book Not Available or Invalid Book ID");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    void returnBook(int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Returned Successfully");
            } else {
                System.out.println("Invalid Book ID");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    void displayAvailableBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM books WHERE availableCopies > 0";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Book ID: " + rs.getInt("bookId"));
                System.out.println("Book Name: " + rs.getString("bookName"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Available Copies: " + rs.getInt("availableCopies"));

                System.out.println("-----------------------");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}