package statement;


import java.sql.*;

public class StatementTest {
	
	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","shruti5");
		Statement stmt=con.createStatement();
		String query="insert into student values(1,'Shruti',22)";
		
		int i=stmt.executeUpdate(query);
		
		System.out.println(i +" row inserted");
		
		stmt.close();
		con.close();
		
	}

}
