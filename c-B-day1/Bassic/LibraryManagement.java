import java.util.Scanner;
class Book {
    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;
    }
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        if (issued) {
            System.out.println("Status: Issued");
        } else {
            System.out.println("Status: Available");
        }
    }
    void issueBook() {
        if (issued == false) {
            issued = true;
            System.out.println("Book issued successfully");

        } else {

            System.out.println("Book is already issued");
        }
    }
    void returnBook() {

        if (issued == true) {

            issued = false;
            System.out.println("Book returned successfully");

        } else {

            System.out.println("Book is not issued");
        }
    }
    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }
}

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Book b1 = new Book(101, "Java Programming", "James Gosling");

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Display Book Details");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    b1.displayBook();
                    break;

                case 2:
                    b1.issueBook();
                    break;

                case 3:
                    b1.returnBook();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}