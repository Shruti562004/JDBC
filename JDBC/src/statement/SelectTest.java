package statement;


import java.sql.*;

public class SelectTest {
	
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","shruti5");	
		
	Statement stmt=con.createStatement();
	
	
	String query="select * from student";
	
	ResultSet rs=stmt.executeQuery(query);
	
	while(rs.next()) {
		System.out.println(rs.getInt(1));
		System.out.println(rs.getString(2));
		System.out.println(rs.getInt(3));
	}
	
	
	
	
	
	
	}

}
