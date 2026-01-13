package view;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;

import javax.swing.border.BevelBorder;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.FlowLayout;
import javax.swing.JTable;
import java.awt.Color;
import javax.swing.table.DefaultTableModel;
import javax.swing.ListSelectionModel;
import javax.swing.JScrollPane;

public class AdminHomeView extends JFrame {

	private JPanel contentPane;
	private JTextField txtUserId;
	private JTextField txtFirstName;
	private JTextField txtLastName;
	private JTextField txtPostal;
	private JTextField txtAddress;
	private JTextField txtPhone;
	
	private JButton btnInsert;
	private JButton btnUpdate;
	private JButton btnDelete;
	private JButton btnReset;
	private JButton btnSearch;
	private JButton btnExit;
	private JButton btnRoleUp;
	private JButton btnRoleDown;
	
	
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminHomeView frame = new AdminHomeView();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AdminHomeView() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 720, 480);
		contentPane = new JPanel();
		contentPane.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(null);
		panel.setBounds(10, 11, 684, 54);
		contentPane.add(panel);
		
		JLabel lblNewLabel = new JLabel("UniBase");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 40));
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("User ID");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1.setBounds(35, 69, 54, 20);
		contentPane.add(lblNewLabel_1);
		
		txtUserId = new JTextField();
		txtUserId.setHorizontalAlignment(SwingConstants.LEFT);
		txtUserId.setColumns(15);
		txtUserId.setBounds(101, 71, 126, 20);
		contentPane.add(txtUserId);
		
		JLabel lblNewLabel_1_1 = new JLabel("First Name");
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_1.setBounds(10, 98, 76, 20);
		contentPane.add(lblNewLabel_1_1);
		
		txtFirstName = new JTextField();
		txtFirstName.setHorizontalAlignment(SwingConstants.LEFT);
		txtFirstName.setColumns(15);
		txtFirstName.setBounds(101, 100, 126, 20);
		contentPane.add(txtFirstName);
		
		JLabel lblNewLabel_1_2 = new JLabel("Last Name");
		lblNewLabel_1_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_2.setBounds(257, 98, 74, 20);
		contentPane.add(lblNewLabel_1_2);
		
		txtLastName = new JTextField();
		txtLastName.setHorizontalAlignment(SwingConstants.LEFT);
		txtLastName.setColumns(15);
		txtLastName.setBounds(336, 100, 126, 20);
		contentPane.add(txtLastName);
		
		JLabel lblNewLabel_1_3 = new JLabel("Postal");
		lblNewLabel_1_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_3.setBounds(287, 129, 44, 20);
		contentPane.add(lblNewLabel_1_3);
		
		txtPostal = new JTextField();
		txtPostal.setHorizontalAlignment(SwingConstants.LEFT);
		txtPostal.setColumns(15);
		txtPostal.setBounds(336, 129, 126, 20);
		contentPane.add(txtPostal);
		
		JLabel lblNewLabel_1_4 = new JLabel("Address");
		lblNewLabel_1_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_4.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_4.setBounds(20, 129, 76, 20);
		contentPane.add(lblNewLabel_1_4);
		
		txtAddress = new JTextField();
		txtAddress.setHorizontalAlignment(SwingConstants.LEFT);
		txtAddress.setColumns(15);
		txtAddress.setBounds(101, 129, 126, 20);
		contentPane.add(txtAddress);
		
		JLabel lblNewLabel_1_5 = new JLabel("Phone");
		lblNewLabel_1_5.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_5.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1_5.setBounds(287, 71, 44, 20);
		contentPane.add(lblNewLabel_1_5);
		
		txtPhone = new JTextField();
		txtPhone.setHorizontalAlignment(SwingConstants.LEFT);
		txtPhone.setColumns(15);
		txtPhone.setBounds(336, 71, 126, 20);
		contentPane.add(txtPhone);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 155, 487, 275);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null, null, null},
			},
			new String[] {
				"User ID", "First Name", "Last Name", "Address", "Postal Code", "Phone", "Role"
			}
		));
		scrollPane.setViewportView(table);
		
		btnInsert = new JButton("Insert");
		btnInsert.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnInsert.setBounds(507, 66, 187, 39);
		contentPane.add(btnInsert);
		
		btnUpdate = new JButton("Update");
		btnUpdate.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnUpdate.setBounds(507, 116, 187, 39);
		contentPane.add(btnUpdate);
		
		btnDelete = new JButton("Delete");
		btnDelete.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnDelete.setBounds(507, 166, 187, 39);
		contentPane.add(btnDelete);
		
		btnExit = new JButton("Exit");
		btnExit.setForeground(Color.RED);
		btnExit.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnExit.setBounds(507, 391, 187, 39);
		contentPane.add(btnExit);
		
		btnSearch = new JButton("Search");
		btnSearch.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnSearch.setBounds(507, 216, 187, 39);
		contentPane.add(btnSearch);
		
		btnReset = new JButton("Reset");
		btnReset.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnReset.setBounds(507, 266, 187, 39);
		contentPane.add(btnReset);
		
		btnRoleUp = new JButton("+");
		btnRoleUp.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnRoleUp.setBounds(640, 316, 54, 32);
		contentPane.add(btnRoleUp);
		
		btnRoleDown = new JButton("-");
		btnRoleDown.setFont(new Font("Tahoma", Font.PLAIN, 25));
		btnRoleDown.setBounds(640, 351, 54, 32);
		contentPane.add(btnRoleDown);
		
		JLabel lblNewLabel_2 = new JLabel("Role");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblNewLabel_2.setBounds(507, 316, 123, 64);
		contentPane.add(lblNewLabel_2);
	}
	
	// Getter for TextFields
	public String getUserID() {
		return txtUserId.getText();
	}
	
	public String getFirstName() {
		return txtFirstName.getText();
	}
	
	public String getLastName() {
		return txtLastName.getText();
	}
	
	public String getAddress() {
		return txtAddress.getText();
	}
	
	public String getPostal() {
		return txtPostal.getText();
	}
	
	public String getPhone() {
		return txtPhone.getText();
	}
	
	
	// Setter for TextFields
	public void setUserID(String userId) {
		txtUserId.setText(userId);
	}
	
	public void setFirstName(String firstname) {
		txtFirstName.setText(firstname);
	}
	
	public void setLastName(String lastname) {
		txtLastName.setText(lastname);
	}
	
	public void setAddress(String address) {
		txtAddress.setText(address);
	}
	
	public void setPostal(String postal) {
		txtPostal.setText(postal);
	}
	
	public void setPhone(String phone) {
		txtPhone.setText(phone);
	}
	
	
	// Buttons Listeners
	public void addInsertListener(ActionListener listener) {
		btnInsert.addActionListener(listener);
	}
	
	public void addUpdateListener(ActionListener listener) {
		btnUpdate.addActionListener(listener);
	}
	
	public void addDeleteListener(ActionListener listener) {
		btnDelete.addActionListener(listener);
	}
	
	public void addSearchListener(ActionListener listener) {
		btnSearch.addActionListener(listener);
	}
	
	public void addResetListener(ActionListener listener) {
		btnReset.addActionListener(listener);
	}
	
	public void addExitListener(ActionListener listener) {
		btnExit.addActionListener(listener);
	}
	
	// Table
	public JTable getTable() {
		return table;
	}
	
	public void updateTable(DefaultTableModel tableData) {
		table.setModel(tableData);
	}
	
	public void addTableMouseListener(MouseListener listener) {
		table.addMouseListener(listener);
	}
}
