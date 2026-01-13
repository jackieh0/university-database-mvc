package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import model.AdminHomeModel;
import model.LoginModel;
import model.SignUpModel;
import view.AdminHomeView;
import view.LoginView;
import view.SignUpView;

public class Controller {
	
	private LoginModel loginModel;
	private LoginView loginView;
	private SignUpView signupView;
	private SignUpModel signupModel;
	private AdminHomeView adminHomeView;
	private AdminHomeModel adminHomeModel;
	
	public static void main(String[] args) {
		LoginModel loginModel = new LoginModel();
		LoginView loginView = new LoginView();
		new Controller(loginModel, loginView);
		loginView.setVisible(true);
	}
	
	public Controller (LoginModel loginModel, LoginView loginView) {
		this.loginModel = loginModel;
		this.loginView = loginView;
		this.loginView.addSignInListener(new SignInListener());
		this.loginView.addRegisterListener(new RegisterListener());
		}
	
	public Controller (SignUpModel signupModel, SignUpView signupView) {
		this.signupModel = signupModel;
		this.signupView = signupView;
		this.signupView.addSignUpListener(new SignUpListener());
		this.signupView.addBacktoSignInListener(new BackToSignInListener());
	}
	
	public Controller (AdminHomeModel adminHomeModel, AdminHomeView adminHomeView) {
		this.adminHomeModel = adminHomeModel;
		this.adminHomeView = adminHomeView;
		this.adminHomeView.addInsertListener(new InsertListener());
		this.adminHomeView.addUpdateListener(new UpdateListener());
		this.adminHomeView.addDeleteListener(new DeleteListener());
		this.adminHomeView.addSearchListener(new SearchListener());
		this.adminHomeView.addResetListener(new ResetListener());
		this.adminHomeView.addExitListener(new ExitListener());
		this.adminHomeView.addTableMouseListener(new TableMouseListener());
	}
	
	public void LoginViewToSignupView() {
		loginView.dispose();
		signupView = new SignUpView();
		new Controller(signupModel, signupView);
		signupView.setVisible(true);
	}
	
	public void SignupViewToLoginView() {
		signupView.dispose();
		loginView = new LoginView();
		new Controller(loginModel, loginView);
		loginView.setVisible(true);
	}
	/* 
	public void LoginViewToAdminHomeView() {
		loginView.dispose();
		signupView = new SignUpView();
		new Controller(signupModel, signupView);
		signupView.setVisible(true);
	}
	
	public void LoginViewToUserHomeView() {
		loginView.dispose();
		View = new View();
		new Controller(Model, View);
		View.setVisible(true);
	}*/
	
	
	// ------------- LoginView Button Listeners -------------
	class SignInListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			String username = loginView.getUsername();
			String password = loginView.getPassword();
		// Move to LoginModel - call method from LoginModel
			if (username != "") { // add condition to see if account is admin 
				
			} else if () { // if account is user/student
				
			} else if () { // wrong password
				
			} else { //
				JOptionPane.showMessageDialog(loginView, "Please create an account.");
				LoginViewToSignupView();
			}
			
		}
		
	}
	
	class RegisterListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			LoginViewToSignupView();
		}
		
	}
	
	
	// ------------- SignUpView Button Listeners ------------- 
	class SignUpListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			String firstname = signupView.getFirstName();
			String lastname = signupView.getLastName();
			String username = signupView.getUsername();
			String password = signupView.getPassword();
			String confirmPassword = signupView.getConfirmPassword();
		// Move to SignUpModel - call method from SignupModel
			if () { // all fields filled in
				JOptionPane.showMessageDialog(signupView, "Successfully created account, please log in.");
				SignupViewToLoginView();
			} else if () { // passwords dont match
				JOptionPane.showMessageDialog(signupView, "Passwords do not match, please try again.");
			} else if () { // username taken 
				JOptionPane.showMessageDialog(signupView, "Username is already taken.");
			} else { // if any fields are empty -> prompt
				JOptionPane.showMessageDialog(signupView, "There are empty fields, please fill them in.");
			}
		}
		
	}
	
	class BackToSignInListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			SignupViewToLoginView();
		}
		
	}
	
	
	// ------------- AdminHomeView ------------- 
	class InsertListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			String userId = adminHomeView.getLastName();
			String firstname = adminHomeView.getFirstName();
			String lastname = adminHomeView.getLastName();
			String address = adminHomeView.getAddress();
			String postal = adminHomeView.getPostal();
			String phone = adminHomeView.getPhone();

			try {
				adminHomeModel.insertUser(userId, firstname, lastname, address, postal, phone);
				DefaultTableModel table = adminHomeModel.updateTableData();
				updateTable(table);
			} catch (ClassNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
		}
		
	}
	
	class UpdateListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			String userId = adminHomeView.getLastName();
			String firstname = adminHomeView.getFirstName();
			String lastname = adminHomeView.getLastName();
			String address = adminHomeView.getAddress();
			String postal = adminHomeView.getPostal();
			String phone = adminHomeView.getPhone();

			try {
				adminHomeModel.updateUser(userId, firstname, lastname, address, postal, phone);
				DefaultTableModel newTable = adminHomeModel.updateTableData();
				updateTable(newTable);
			} catch (ClassNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		
	}
	
	class DeleteListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			JTable table = adminHomeView.getTable();
			DefaultTableModel tableModel = (DefaultTableModel) table.getModel();
			int selectedIndex = table.getSelectedRow();
			
			int id = Integer.parseInt(tableModel.getValueAt(selectedIndex, 0).toString());
			
			try {
				adminHomeModel.deleteUser(id);
				DefaultTableModel newTable = adminHomeModel.updateTableData();
				updateTable(newTable);
			} catch (ClassNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		
	}
	
	class SearchListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			String userId = adminHomeView.getLastName();
			String firstname = adminHomeView.getFirstName();
			String lastname = adminHomeView.getLastName();
			String address = adminHomeView.getAddress();
			String postal = adminHomeView.getPostal();
			String phone = adminHomeView.getPhone();

			try {
				adminHomeModel.searchUser(userId, firstname, lastname, address, postal, phone);
				DefaultTableModel table = adminHomeModel.updateTableData();
				updateTable(table);
			} catch (ClassNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		
	}
	
	class ResetListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			
		}
		
	}
	
	class RoleUpListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			
		}
		
	}
	
	class RoleDownListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			
		}
		
	}
	
	class ExitListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			
		}
		
	}
	
	
	
	public void updateTable(DefaultTableModel table) throws ClassNotFoundException {
		adminHomeView.updateTable(table);
	}
	
	class TableMouseListener implements MouseListener {

		@Override
		public void mouseClicked(MouseEvent e) {
			JTable table = adminHomeView.getTable();
			DefaultTableModel tableModel = (DefaultTableModel) table.getModel();
			int selectedIndex = table.getSelectedRow();
			
			adminHomeView.setUserID(tableModel.getValueAt(selectedIndex, 1).toString());
			adminHomeView.setFirstName(tableModel.getValueAt(selectedIndex, 2).toString());
			adminHomeView.setLastName(tableModel.getValueAt(selectedIndex, 3).toString());
			adminHomeView.setAddress(tableModel.getValueAt(selectedIndex, 4).toString());
			adminHomeView.setPostal(tableModel.getValueAt(selectedIndex, 5).toString());
			adminHomeView.setPhone(tableModel.getValueAt(selectedIndex, 6).toString());
		}

		@Override
		public void mousePressed(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mouseReleased(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mouseEntered(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void mouseExited(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}
		
	}

}
