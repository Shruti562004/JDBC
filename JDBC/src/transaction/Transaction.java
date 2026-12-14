package transaction;

import java.sql.*;

public class Transaction {
	
	public static void main(String[] args) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","shruti5");
	try {	
		con.setAutoCommit(false);
		
		PreparedStatement ps1=con.prepareStatement("update student set age=age+1 where id=?");
		
		ps1.setInt(1, 1);
		int i=ps1.executeUpdate();
		
PreparedStatement ps2=con.prepareStatement("update student set age=age+1 where id=?");
		
		ps2.setInt(1, 2);
		int i1=ps2.executeUpdate();
		con.commit();
		
		System.out.println("Transaction commit back");
	}
	
	catch(Exception e) {
		con.rollback();
		System.out.println("Transaction rolled back");
		e.printStackTrace();
		
	}
	finally {
		con.close();
	}
		
	}

}
