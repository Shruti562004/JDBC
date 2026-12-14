package storedfunction;

import java.sql.*;

public class StoredFunction {

    public static void main(String[] args) throws Exception {

        // 1. Establish connection
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company",
            "root",
            "root"
        );

        // 2. Prepare CallableStatement
        CallableStatement cs =
            con.prepareCall("{? = call calculateSalary(?)}");

        // 3. Register return parameter
        cs.registerOutParameter(1, Types.INTEGER);

        // 4. Set input parameter
        cs.setInt(2, 30000);

        // 5. Execute function
        cs.execute();

        // 6. Get returned value
        int result = cs.getInt(1);

        System.out.println("Updated Salary: " + result);

        // 7. Close resources
        cs.close();
        con.close();
    }
}