public void updateEmployee(int id, double salary) {

    try {
        Connection con = DBConnection.getConnection();

        String sql =
        "UPDATE employees SET salary=? WHERE employee_id=?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Employee Updated");

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}