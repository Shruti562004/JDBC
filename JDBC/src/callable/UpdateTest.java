package callable;


import java.sql.*;

public class UpdateTest {
	
	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","shruti5");
		
		CallableStatement cs=con.prepareCall("{call getStudent()}");
		
		int i=cs.executeUpdate();
		
		System.out.println(i +"  row affected");
	}

}
