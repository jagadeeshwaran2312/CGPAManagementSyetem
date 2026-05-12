package application.Controller;

import java.sql.SQLException;
import application.BackEnd.DBController;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceBox;

public class AddBatchFXMLController {
	
	@FXML
	private TextField Batch_Field;
	
	@FXML
	private ChoiceBox<String> Dept_ID_Choice_Box;
	
	private AdminFXMLController Admin;
	private DBController db;
	
	public void setControllers(AdminFXMLController Admin,DBController db) {
		this.Admin = Admin;
		this.db = db;
		try {
			Dept_ID_Choice_Box.setItems(db.Load_Dept_ID_List());
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("List of Dept ID is not loading!");
			alt.show();
			return;
		}
	}
	
	@FXML
	void Clear() {
		Batch_Field.clear();
		Dept_ID_Choice_Box.getSelectionModel().clearSelection();
		Batch_Field.requestFocus();
	}
	
	@FXML
	private void Add_New_Batch() {
		String Batch = Batch_Field.getText();
		String Dept_ID = Dept_ID_Choice_Box.getSelectionModel().getSelectedItem();
		
		if(Batch.isEmpty() || Dept_ID_Choice_Box.getSelectionModel().isEmpty()) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Invalid Batch Credentials");
			alt.setContentText("Enter Both Batch Year and Department ID to Create new Batch");
			alt.show();
			return;
		}
		
		if(Batch.length() > 4) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for Batch is 8");
			alt.show();
			return;
		}
		
		if(Dept_ID.length() > 10) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("Lenthg Exited");
			alt.setContentText("Maximum length for DeptID is 10");
			alt.show();
			return;
		}
		
		try {
			db.Add_New_Batch(Batch, Dept_ID);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Duplicates Batch Credentials");
			alt.setContentText("Already Batch with this Year and Department is Created");
			alt.show();
		}
		Clear();
		Admin.Refresh_Batch_Table();
		Admin.Load_Batch_Year();
		Admin.Clear_Course_Type_Table();
		Admin.Clear_Student_Grade_Table();
	}

}
