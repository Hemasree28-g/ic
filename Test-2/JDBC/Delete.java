public void deleteEmployee(int id) {

    try {
        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM employees WHERE employee_id=?";

        PreparedStatement ps =con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Employee Deleted");

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
