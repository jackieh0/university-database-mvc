package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConnect {

	private static final String user = "";
	private static final String pw = "";
	private static final String db = "";
	private static final String account_db = "";
	
	public JdbcConnect() {

	}

	public Connection createConnection() throws ClassNotFoundException {
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/"+db, user, pw);
			System.out.println("Connection Successful.");
			return con;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
public Connection createAccountConnection() throws ClassNotFoundException {
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/"+account_db, user, pw);
			System.out.println("Connection Successful.");
			return con;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
}
