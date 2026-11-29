class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // 1. Retrieve Employees From Database

        System.out.println("========== RETRIEVE EMPLOYEES ==========");

        dao.retrieveEmployees();

        // 2. Display All Employees

        dao.displayEmployees();

        // 3. Search Employee Using get()

        System.out.println("\n========== SEARCH EMPLOYEE ==========");

        dao.searchEmployee(102);

        // 4. Check Employee ID Using containsKey()

        System.out.println("\n========== CHECK EMPLOYEE ID ==========");

        dao.checkEmployee(103);

        // 5. Update Employee Salary

        System.out.println("\n========== UPDATE SALARY ==========");

        dao.updateSalary(101, 65000);

        // Display Updated Employee

        dao.searchEmployee(101);

        // 6. Display Employees By Department

        System.out.println("\n========== DEPARTMENT-WISE EMPLOYEES ==========");

        dao.displayByDepartment("IT");

        // 7. Remove Employee From HashMap

        System.out.println("\n========== REMOVE EMPLOYEE ==========");

        dao.removeEmployee(105);

        // 8. Display Remaining Employees

        dao.displayEmployees();

        // 9. Display Total Employees

        dao.displayTotalEmployees();
    }
}