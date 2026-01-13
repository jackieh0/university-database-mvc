package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jdbc.JdbcConnect;

public class SignUpModel {
	
	private JdbcConnect jdbc;
	private Connection con;
	private PreparedStatement pst;
	private ResultSet rs;
	
	private String firstName;
	private String lastName;
	private String username;
	private String password;
	
	public boolean verifyAccount(String user, String email) throws ClassNotFoundException {
		String username;
		String password;
		
		try {
			con = jdbc.createAccountConnection();
			pst = con.prepareStatement("SELECT * FROM school_db"); // add variable to access database
			rs = pst.executeQuery();
			//store into local variable -> if statement to see if it exists
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (username == user) {
			return true;
		}
		return false;
	}
	
	public void registerAccount(String firstname, String lastname, String username, String password) throws ClassNotFoundException {
		try {
			con = jdbc.createConnection();
			pst = con.prepareStatement("INSERT INTO school_db(UserID, First Name, Last Name, Address, Postal Code, Phone) VALUES (?, ?, ?, ?, ?, ?)");

			pst.setString(2, firstName);
			pst.setString(3, lastName);
			//pst.setString(7, role); default sets to student
			pst.executeUpdate();
			
			// Register account to Account db
			con = jdbc.createAccountConnection();
			pst = con.prepareStatement("INSERT INTO school_db(UserID, Username, Password) VALUES (?, ?, ?)");

			pst.setString(2, username);
			pst.setString(3, password);
			//pst.setString(7, role); default sets to student
			pst.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
