abstract class LibraryMember {
    int memberId;
    String memberName;
    LibraryMember(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    abstract int calculateBorrowLimit();

    void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Borrow Limit: " + calculateBorrowLimit());
    }
}