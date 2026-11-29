class Book {
    int bookId;
    String bookName;
    String author;
    int availableCopies;
    Book(int bookId, String bookName, String author, int availableCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.availableCopies = availableCopies;
    }
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Available Copies: " + availableCopies);
    }
}