package application.Controller;

import application.BackEnd.DBController;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

public class AddCourseFXMLController {
	
	private AdminFXMLController Admin;
	private DBController db;
	
	public void setController(AdminFXMLController Admin,DBController db) {
	    this.Admin = Admin;
	    this.db = db;
	}
	
	@FXML
	private TextField Course_ID_Field,Course_Name_Field;
	
	@FXML
	void Clear() {
		Course_ID_Field.clear();
		Course_Name_Field.clear();
		Course_ID_Field.requestFocus();
	}
	
	@FXML
	void Add_New_Course() {
		String Course_ID = Course_ID_Field.getText().toUpperCase();
		String Course_Name = Course_Name_Field.getText();
		
		if(Course_ID.isEmpty() || Course_Name.isEmpty()) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Invalid Course Credentials");
			alt.setContentText("Enter Both Course ID and Course Name to add new Course");
			alt.show();
			return;
		}
		
		if(Course_ID.length() > 8) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for Course_ID is 8");
			alt.show();
			return;
		}
		
		if(Course_Name.length() > 60) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for Course Name is 60");
			alt.show();
			return;
		}
		
		try {
			db.Add_New_Course(Course_ID, Course_Name);
		} catch (Exception e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Duplicate Entry");
			alt.setContentText("Already this Course ID is Available in the Courses");
			alt.show();
			return;
		}
		Clear();
		Admin.Refresh_Course_Table();
	}
}
