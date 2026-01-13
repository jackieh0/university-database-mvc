package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Vector;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.mysql.cj.jdbc.JdbcConnection;


import jdbc.JdbcConnect;

public class AdminHomeModel {
	
	private JdbcConnect jdbc;
	private Connection con;
	private PreparedStatement pst;
	private ResultSet rs;
	private JTable table;
	
	public DefaultTableModel updateTableData() throws ClassNotFoundException {
		try {
			con = jdbc.createConnection();
			pst = con.prepareStatement("SELECT * FROM school_db");
			rs = pst.executeQuery();
			
			ResultSetMetaData rsmd = rs.getMetaData();
			int columnCount = rsmd.getColumnCount();
			
			table.setModel(new DefaultTableModel(
					new Object[][] {
						{null, null, null, null, null, null, null},
					},
					new String[] {
						"User ID", "First Name", "Last Name", "Address", "Postal Code", "Phone", "Role"
					}
				));
			
			DefaultTableModel dataTable = (DefaultTableModel) table.getModel();
			dataTable.setRowCount(0);
			
			while (rs.next()) {
				Vector columnData = new Vector();
				for(int i = 1; i <= columnCount; i++) {
					columnData.add(rs.getString("UserID"));
					columnData.add(rs.getString("First Name"));
					columnData.add(rs.getString("Last Name"));
					columnData.add(rs.getString("Address"));
					columnData.add(rs.getString("Postal Code"));
					columnData.add(rs.getString("Phone"));
					columnData.add(rs.getString("Role"));
				}
				dataTable.addRow(columnData);
				return dataTable;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public void insertUser(String userId, String firstName, String lastName, String address, String postal, String phone) throws ClassNotFoundException {
		try {
			con = jdbc.createConnection();
			pst = con.prepareStatement("INSERT INTO school_db(UserID, First Name, Last Name, Address, Postal Code, Phone) VALUES (?, ?, ?, ?, ?, ?)");
			
			pst.setString(1, userId);
			pst.setString(2, firstName);
			pst.setString(3, lastName);
			pst.setString(4, address);
			pst.setString(5, postal);
			pst.setString(6, phone);
			//pst.setString(7, role); default sets to student
			pst.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void updateUser(String userId, String firstName, String lastName, String address, String postal, String phone) throws ClassNotFoundException  {
		try {
			con = jdbc.createConnection();
			pst = con.prepareStatement("UPDATE school_db SET UserID=?, First Name=?, Last Name=?, Address=?, Postal Code=?, Phone=?");
			
			pst.setString(1, userId);
			pst.setString(2, firstName);
			pst.setString(3, lastName);
			pst.setString(4, address);
			pst.setString(5, postal);
			pst.setString(6, phone);
			//pst.setString(7, role);
			pst.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void deleteUser(int id) throws ClassNotFoundException {
		try {
			con = jdbc.createConnection();
			pst = con.prepareStatement("DELETE FROM school_db WHERE UserID=?");
			
			
			pst.setInt(1, id);
			pst.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public void searchUser(String userId, String firstName, String lastName, String address, String postal, String phone) {
		
	}
}
