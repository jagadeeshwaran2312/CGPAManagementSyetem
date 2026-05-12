package application.Controller;

import java.sql.SQLException;

import application.BackEnd.DBController;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Alert.AlertType;

public class AddCourseTypeFXMLController {
	
	private String Batch,Dept_ID;
	private AdminFXMLController Admin;
	private DBController db;
	
	public void setController(AdminFXMLController Admin,DBController db,String Dept_ID,String Batch) {
	    this.Admin = Admin;
	    this.db = db;
	    this.Batch = Batch;
	    this.Dept_ID = Dept_ID;
	}

	@FXML
	private TextField Course_Type_Field,Type_Descp_Field;
	
	@FXML
	private RadioButton Yes_Radio_Btn,No_Radio_Btn;
	
	private ToggleGroup group;
	
	@FXML
	public void initialize() {
		group = new ToggleGroup();
		Yes_Radio_Btn.setToggleGroup(group);
		No_Radio_Btn.setToggleGroup(group);
	}
	
	@FXML
	private void Clear() {
		Course_Type_Field.clear();
		Type_Descp_Field.clear();
		Yes_Radio_Btn.setSelected(false);
		No_Radio_Btn.setSelected(false);
		Course_Type_Field.requestFocus();
	}
	
	@FXML
	private void Add_New_Course_Type() {
		String CourseType = Course_Type_Field.getText();
		String TypeDescp = Type_Descp_Field.getText();
		String CGPACon;
		
		if(CourseType.isEmpty() || TypeDescp.isEmpty()) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Invalid Course Credentials");
			alt.setContentText("Enter Both Course ID and Course Name to add new Course");
			alt.show();
			return;
		}
		if(!Yes_Radio_Btn.isSelected() && !No_Radio_Btn.isSelected()) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Invalid Course Credentials");
			alt.setContentText("Enter Both Course ID and Course Name to add new Course");
			alt.show();
			return;
		}
		
		if(CourseType.length() > 10) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for Course Type is 10");
			alt.show();
			return;
		}
		
		if(TypeDescp.length() > 30) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for Description is 30");
			alt.show();
			return;
		}
		
		try {
			CGPACon = Yes_Radio_Btn.isSelected() ? "Yes" : "No";
			db.Add_New_Course_Type(Dept_ID, Batch, CourseType.toUpperCase(), TypeDescp, CGPACon);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Duplicate Entry");
			alt.setContentText("Already this Course Type is Available in the Course Types");
			alt.show();
			return;
		}
		Clear();
		Admin.Refresh_Course_Type_Table(Dept_ID, Batch);
	}	
}
