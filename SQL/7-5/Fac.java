class FacultyMember extends LibraryMember {

    FacultyMember(int memberId, String memberName) {
        super(memberId, memberName);
    }

    @Override
    int calculateBorrowLimit() {
        return 10;
    }
}