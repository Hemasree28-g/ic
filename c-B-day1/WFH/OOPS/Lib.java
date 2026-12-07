import java.util.ArrayList;
import java.util.Scanner;

// Book Class
class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean available;

    public Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.available = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Availability: " +
                (available ? "Available" : "Issued"));
    }
}

// Member Class
class Member {

    private int memberId;
    private String memberName;
    private ArrayList<Book> borrowedBooks;

    public Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
        borrowedBooks = new ArrayList<>();
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    // Borrow Book
    public void borrowBook(Book book) {

        if (book.isAvailable()) {

            book.setAvailable(false);
            borrowedBooks.add(book);

            System.out.println("Book borrowed successfully!");

        } else {

            System.out.println("Sorry! Book is already issued.");
        }
    }

    // Return Book
    public void returnBook(Book book) {

        if (borrowedBooks.contains(book)) {

            book.setAvailable(true);
            borrowedBooks.remove(book);

            System.out.println("Book returned successfully!");

        } else {

            System.out.println("This book was not borrowed by this member.");
        }
    }

    public void displayBorrowedBooks() {

        System.out.println("\nBorrowed Books by " + memberName);

        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed.");
        } else {
            for (Book book : borrowedBooks) {
                System.out.println(book.getBookName());
            }
        }
    }
}

// Library Class
class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Register Member
    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member registered successfully!");
    }

    // Display All Books
    public void displayBooks() {

        System.out.println("\n========== LIBRARY BOOKS ==========");

        for (Book book : books) {
            book.displayBook();
            System.out.println("-----------------------");
        }
    }

    // Find Book
    public Book findBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    // Find Member
    public Member findMember(int memberId) {

        for (Member member : members) {

            if (member.getMemberId() == memberId) {
                return member;
            }
        }

        return null;
    }
}
