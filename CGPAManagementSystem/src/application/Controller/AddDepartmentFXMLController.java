package application.Controller;

import java.sql.SQLException;

import application.BackEnd.DBController;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class AddDepartmentFXMLController {

	@FXML
	private TextField Dept_ID_Field,Dept_Name_Field;
	
	private AdminFXMLController Admin;
	private DBController db;
	
	public void setControllers(AdminFXMLController Admin,DBController db) {
		this.Admin = Admin;
		this.db = db;
	}
	
	@FXML
	void Clear() {
		Dept_ID_Field.clear();
		Dept_Name_Field.clear();
		Dept_ID_Field.requestFocus(); 
	}
	
	@FXML
	void Add_New_Department() {
		String Dept_ID = Dept_ID_Field.getText().toUpperCase();
		String Dept_Name = Dept_Name_Field.getText();
		
		if(Dept_ID.isEmpty() || Dept_Name.isEmpty()) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Invalid Department Credentials");
			alt.setContentText("Enter Both Department ID and Department Name to add new Department");
			alt.show();
			return;
		}
		
		if(Dept_ID.length() > 10) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for Dept ID is 10");
			alt.show();
			return;
		}
		
		if(Dept_Name.length() > 60) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for Dept Name is 60");
			alt.show();
			return;
		}
		
		try {
			db.Add_New_Department(Dept_ID, Dept_Name);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Duplicated Entry to Department");
			alt.setContentText("Already this Department is Exists");
			alt.show();
		}
		Clear();
		Admin.Refresh_Department_Table();
	}
}
