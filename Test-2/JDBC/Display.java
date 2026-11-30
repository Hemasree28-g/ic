public void viewEmployees() {

    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM employees";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            System.out.println(
                    rs.getInt("employee_id") + " "
                    + rs.getString("employee_name") + " "
                    + rs.getString("designation") + " "
                    + rs.getString("department") + " "
                    + rs.getDouble("salary"));
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}