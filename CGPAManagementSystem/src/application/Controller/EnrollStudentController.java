package application.Controller;

import java.sql.SQLException;
import application.BackEnd.DBController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;

public class EnrollStudentController {
	
	private ToggleGroup group;
	private DBController DBObj;
	
	@FXML
	private void initialize() {
		group = new ToggleGroup();
		Male_Radio_Btn.setToggleGroup(group);
		Female_Radio_Btn.setToggleGroup(group);
		VBox_Details.setFocusTraversable(true);

		Batch_Choice_Box.getSelectionModel().selectedItemProperty().addListener(
		        (obs, oldVal, newVal) -> {
		            if (newVal != null) {
		                Load_DeptID(newVal);
		            }
		        }
		    );
	}
	
	@FXML
	private VBox VBox_Details;
	
	@FXML
	private TextField Stu_Name_Field,Reg_No_Field,DOB_Field;
	
	@FXML
	private ChoiceBox<String> Batch_Choice_Box,Dept_Choice_Box;
	
	@FXML
	private RadioButton Male_Radio_Btn,Female_Radio_Btn;
	
	private AdminFXMLController admin;
	
	void setControllers(AdminFXMLController Admin, DBController db) {
        this.admin = Admin;
        this.DBObj = db;
        Load_Batch();
	}
	
	
	
	@FXML
	private void Enroll_Student(ActionEvent event) {
		String Stu_name = Stu_Name_Field.getText();
		String Reg_No = Reg_No_Field.getText();
		String DOB = DOB_Field.getText();
		
		if(Stu_name.isEmpty() || Reg_No.isEmpty() || DOB.isEmpty()) {
			return;
		}
		
		if(Batch_Choice_Box.getSelectionModel().isEmpty() || Batch_Choice_Box.getSelectionModel().isEmpty() || !((RadioButton)group.getSelectedToggle()).isSelected()) {
			return;
		}

		if(Reg_No.matches("\\d+") != true) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Invalid type");
			alt.setContentText("Register Number should be in Didgits");
			alt.show();
			return;
		}

		if(!DOB.matches("\\d{4}-\\d{2}-\\d{2}")) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Invalid type");
			alt.setContentText("Date Format Should be in (YYYY-MM-DD) ");
			alt.show();
			return;
		}
		
		String Batch = Batch_Choice_Box.getSelectionModel().getSelectedItem();
		String DeptID = Dept_Choice_Box.getSelectionModel().getSelectedItem();
		String Gender = ((RadioButton)group.getSelectedToggle()).getText();
		
		if(Reg_No.length() > 20) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for Reg no is 20");
			alt.show();
			return;
		}
		
		if(Stu_name.length() > 50) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for name is 50");
			alt.show();
			return;
		}
		
		try {
			DBObj.Add_Student(Reg_No,Stu_name,DOB,DeptID,Batch,Gender);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Duplicate Entry");
			alt.setContentText("Reg No is Already Entered");
			alt.show();
			return;
		}
		admin.Refresh_Student_Table();
		Clear(event);
	}
	
	@FXML
	private void Clear(ActionEvent event) {
		Stu_Name_Field.clear();
		Reg_No_Field.clear();
		DOB_Field.clear();
		Batch_Choice_Box.getSelectionModel().clearSelection();
		Dept_Choice_Box.getSelectionModel().clearSelection();
		Male_Radio_Btn.setSelected(false);
		Female_Radio_Btn.setSelected(false);
	}
	
	ObservableList<String> List_Of_Batch;
	public void Load_Batch() {
		try {
			List_Of_Batch = FXCollections.observableArrayList();
			List_Of_Batch.addAll(DBObj.Load_Batch_Year());
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("List of Batch is not Loading!");
			alt.show();
			return;
		}
		Batch_Choice_Box.setItems(List_Of_Batch);
	}
	
	ObservableList<String> List_Of_DeptID;
	public void Load_DeptID(String DeptID) {
		try {
			List_Of_DeptID = FXCollections.observableArrayList();
			List_Of_DeptID.addAll(DBObj.Load_DeptID_List(DeptID));
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("List of Dept ID is not Loading!");
			alt.show();
			return;
		}
		Dept_Choice_Box.setItems(List_Of_DeptID);
	}

}
