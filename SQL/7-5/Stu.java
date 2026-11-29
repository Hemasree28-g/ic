class StudentMember extends LibraryMember {

    StudentMember(int memberId, String memberName) {
        super(memberId, memberName);
    }
    @Override
    int calculateBorrowLimit() {
        return 3;
    }
}