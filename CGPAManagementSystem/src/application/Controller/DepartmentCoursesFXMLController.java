package application.Controller;

import java.io.IOException;
import java.sql.SQLException;

import application.BackEnd.DBController;
import application.Controller.Entities.Course;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class DepartmentCoursesFXMLController {
	
	private AdminFXMLController Admin;
	private DBController db;
	private String Dept_ID,Batch;
	
	void setController(AdminFXMLController Admin,DBController db,String Dept_ID,String Batch) {
		this.Admin = Admin;
		this.db = db;
		this.Dept_ID = Dept_ID;
		this.Batch = Batch;
	}
	
	void Load_Data() {
		Batch_Label.setText(Batch);
		Dept_ID_Label.setText(Dept_ID);
		Load_Dept_Courses_Table();
	}
	
	@FXML
	private Label Batch_Label,Dept_ID_Label;
	
	@FXML
	private TableView<Course> Course_Table;
	
	@FXML
	private TableColumn<Course,String> Course_ID_Col,Course_Name_Col,Course_Type_Col,Type_Descp_Col,CGPA_Con_Col;
	
	@FXML
	private TableColumn<Course,Short> Semester_Col;
	
	@FXML
	private TableColumn<Course,Float> Credit_Col;
	
	@FXML
	private void initialize() {
		
		Course_ID_Col.setCellValueFactory(new PropertyValueFactory<>("Course_ID"));
		Course_Name_Col.setCellValueFactory(new PropertyValueFactory<>("Course_Name"));
		Course_Type_Col.setCellValueFactory(new PropertyValueFactory<>("Course_Type"));
		Type_Descp_Col.setCellValueFactory(new PropertyValueFactory<>("Type_Description"));
		CGPA_Con_Col.setCellValueFactory(new PropertyValueFactory<>("CGPA_Consideration"));
		Semester_Col.setCellValueFactory(new PropertyValueFactory<>("Semester"));
		Credit_Col.setCellValueFactory(new PropertyValueFactory<>("Credit"));
		
	}
	
	@FXML
	private void Clear_Dept_Course_Selection(){
		Admin.Clear_Selection(Course_Table);
	}
	
	ObservableList<Course> Dept_Course_List;
	private void Load_Dept_Courses_Table() {
		Dept_Course_List = FXCollections.observableArrayList();
		try {
			Dept_Course_List.setAll(db.Load_Dept_Course_Table(Dept_ID,Batch));
			Course_Table.setItems(Dept_Course_List);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	void Refresh_Dept_Course_Table() {
		Dept_Course_List = FXCollections.observableArrayList();
		Dept_Course_List.clear();
		Course_Table.getItems().clear();
		try {
			Dept_Course_List.setAll(db.Load_Dept_Course_Table(Dept_ID,Batch));
			Course_Table.setItems(Dept_Course_List);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@FXML
	private void Add_New_Dept_Course() {
		
		String Batch = Batch_Label.getText();
		String Dept_ID = Dept_ID_Label.getText();
		
		if(Batch.isEmpty() || Dept_ID.isEmpty()) {
			return;
		}
		
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/FrontEnd/AddDeptCourse.FXML"));
			Parent root = loader.load();
			
			AddDeptCourseFXMLController controller = loader.getController();
			controller.setControllers(Admin, db, Dept_ID, Batch);

			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			stage.setTitle("Add new Course to the Department");
			stage.setResizable(false);
			stage.show();
		} catch(IOException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("FXML Loading Failed");
			alt.setContentText("Path of the File may be Changed");
			alt.show();
			return;
		}
		Refresh_Dept_Course_Table();
	}
	
	@FXML
	private void Delete_Dept_Course() {
		Course Dept_Course = Course_Table.getSelectionModel().getSelectedItem();
		
		if(Dept_Course == null) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("No Course is Selected");
			alt.setContentText("Please Select any Course in the Table");
			alt.show();
			return;
		}
		
		String Course_ID = Dept_Course.getCourse_ID();
		
		try {
			db.Delete_Dept_Course(Dept_ID, Batch, Course_ID);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Selected Course can't  be Deleted");
			alt.setContentText("Already Students are Enrolled this Courses");
			alt.show();
		}
		Refresh_Dept_Course_Table();
	}
}
