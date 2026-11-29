class Main {

    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();

        Book b1 = new Book(101, "Java Programming", "James Gosling", 5);
        Book b2 = new Book(102, "Python Programming", "Guido", 3);
        Book b3 = new Book(103, "SQL Basics", "John", 4);
        System.out.println("===== ADD BOOKS =====");
        dao.addBook(b1);
        dao.addBook(b2);
        dao.addBook(b3);
        System.out.println("\n===== ALL BOOKS =====");
        dao.displayBooks();
        LibraryMember m1 = new StudentMember(1, "Ravi");
        LibraryMember m2 = new FacultyMember(2, "Krishna");
        System.out.println("\n===== REGISTER MEMBERS =====");
        dao.registerMember(m1);
        dao.registerMember(m2);
        System.out.println("\n===== MEMBER DETAILS =====");
        m1.displayMember();
        System.out.println();
        m2.displayMember();
        System.out.println("\n===== SEARCH BOOK =====");
        dao.searchBook(101);
        System.out.println("\n===== ISSUE BOOK =====");
        dao.issueBook(101);
        System.out.println("\n===== RETURN BOOK =====");
        dao.returnBook(102);
        System.out.println("\n===== AVAILABLE BOOKS =====");
        dao.displayAvailableBooks();
    }
}