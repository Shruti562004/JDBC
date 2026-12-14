package preparedstatement;

import java.sql.*;

public class PreparedTest {

	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","shruti5");
		
		
		PreparedStatement pst=con.prepareStatement("insert into student values(?,?,?)");
		
		pst.setInt(1, 2);
		pst.setString(2, "Sandeep");
		pst.setInt(3,23);
		
		
		
		int i=pst.executeUpdate();
		
		System.out.println(i + "row affected");
		
		
		con.close();
		pst.close();
		
	}
}
