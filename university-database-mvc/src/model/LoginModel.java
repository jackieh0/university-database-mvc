package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jdbc.JdbcConnect;

public class LoginModel {

	private JdbcConnect jdbc;
	private Connection con;
	private PreparedStatement pst;
	private ResultSet rs;
	
	public boolean verifyLogin(String user, String pass) throws ClassNotFoundException {
		String username;
		String password;
		
		try {
			con = jdbc.createConnection();
			pst = con.prepareStatement("SELECT * FROM school_db");
			rs = pst.executeQuery();
			//store into local variable -> if statement to see if it exists
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (username == user && password == pass) {
			return true;
		}
		return false;
	}
	
}
