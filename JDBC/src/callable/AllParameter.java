package callable;

import java.sql.*;

public class AllParameter {

    public static void main(String[] args) throws Exception {

        // 1. Establish connection
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company",
            "root",
            "root"
        );

        // 2. Prepare CallableStatement
        CallableStatement cs =
            con.prepareCall("{call employeeDetails(?, ?, ?)}");

        // 3. Set IN parameter
        cs.setInt(1, 101);

        // 4. Register OUT parameter
        cs.registerOutParameter(2, Types.VARCHAR);

        // 5. Set and register INOUT parameter
        cs.setInt(3, 0);
        cs.registerOutParameter(3, Types.INTEGER);

        // 6. Execute procedure
        cs.execute();

        // 7. Get OUT and INOUT values
        String name = cs.getString(2);
        int salary = cs.getInt(3);

        System.out.println("Employee Name: " + name);
        System.out.println("Updated Salary: " + salary);

        // 8. Close resources
        cs.close();
        con.close();
    }
}