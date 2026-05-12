package application.Controller;

import java.io.IOException;
import java.sql.SQLException;
import application.BackEnd.DBController;
import application.Controller.Entities.Course;
import application.Controller.Entities.Department;
import application.Controller.Entities.Student;
import application.Controller.Entities.StudentCourse;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class AdminFXMLController {
	
	@FXML
	private AnchorPane Dashboard_Pane,Courses_Pane,Departments_Pane,Students_CGPA_Pane,Students_Pane;
	
	@FXML
	private ChoiceBox<String> Batch_Year_Choice_Box,Batch_Dept_ID_Choice_Box,Batch_Year_Choice_Box1,Batch_Dept_ID_Choice_Box1;
	
	private DBController DBObj;
	
	@FXML
	private Label Course_Label,Dept_Label,Batch_Label,Student_Label;
	
	@FXML
	private TableView<Course> Course_Table;
	
	@FXML
	private TableColumn<Course,String> Course_ID_Col,Course_Name_Col;
	
	@FXML
	private TableView<Department> Department_Table;
	
	@FXML
	private TableColumn<Department,String> Dept_ID_Col,Dept_Name_Col;
	
	@FXML
	private TableView<Department> Batch_Table;
	
	@FXML
	private TableColumn<Department,Short> Batch_Col;
	
	@FXML
	private TableColumn<Department,String> Batch_Dept_ID_Col;
	
	@FXML
	private TableView<Course> Course_Type_Table;
	
	@FXML
	private TableColumn<Course,String> Course_Type_Col;
	
	@FXML
	private TableColumn<Course,String> Type_Description_Col;
	
	@FXML
	private TableColumn<Course,String> CGPA_Consideration_Col;
	
	@FXML
	private TableView<StudentCourse> Dept_Stu_Grades_Table;
	
	@FXML
	private TableColumn<StudentCourse,Long> Stu_Grade_Reg_No_Col;
	
	@FXML
	private TableColumn<StudentCourse,String> Dept_Stu_Name_Col; 
	
	@FXML
	private TableColumn<StudentCourse,String> Dept_Course_ID_Col;
	
	@FXML
	private TableColumn<StudentCourse,String> Dept_Course_Name_Col;
	
	@FXML
	private TableColumn<StudentCourse,Short> Dept_Semester_Col;
	
	@FXML
	private TableColumn<StudentCourse,Float> Dept_Credit_Col;
	
	@FXML
	private TableColumn<StudentCourse,String> Dept_Grade_Col;
	
	@FXML
	private TableView<Student> Student_Table;
	
	@FXML
	private TableColumn<Student,Long> Reg_No_Col;
	
	@FXML
	private TableColumn<Student,String> Stu_Name_Col;
	
	@FXML
	private TableColumn<Student,String> DOB_Col;
	
	@FXML
	private TableColumn<Student,String> Stu_Dept_Col;
	
	@FXML
	private TableColumn<Student,Short> Stu_Batch_Col;
	
	@FXML
	private TableColumn<Student,String> Stu_Gender_Col;
	
	@FXML
	private TableColumn<Student,Byte> Stu_Semester_Col;
	
	@FXML
	private TableColumn<Student,Float> CGPA_Col;
	
	@FXML
	private TableView<Student> Login_Table;
	
	@FXML
	private TableColumn<Student,Long> Login_Reg_No_Col;
	
	@FXML
	private TableColumn<Student,String> Login_Stu_Name_Col;
	
	@FXML
	private TableColumn<Student,String> Login_Data_Col;
	
	@FXML
	private TableColumn<Student,String> Login_Time_Col;
	
	@FXML
	private TableView<Student> Student_CGPA_Table;
	
	@FXML
	private TableColumn<Student,Long> CGPA_Reg_No_Col;
	
	@FXML
	private TableColumn<Student,Short> Stu_Sem_Col;
	
	@FXML
	private TableColumn<Student,Float> Stu_GPA_Col;
	
	@FXML
	private TableColumn<Student,Float> Stu_CGPA_Col;
	
	@FXML
	private TableColumn<Student,Float> Stu_TGP_Col;
	
	@FXML
	private TableColumn<Student,Float> Stu_TCP_Col;
	
	@FXML
	private void initialize() {
		
		try {
			DBObj = DBController.EStablishConnection();
		}catch(Exception e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("DB Connection Failed");
			alt.setContentText("Please Restart the application");
			alt.show();
			return;
		}
		
		Course_ID_Col.setCellValueFactory(new PropertyValueFactory<Course,String>("Course_ID"));
		Course_Name_Col.setCellValueFactory(new PropertyValueFactory<Course,String>("Course_Name"));
		
		Load_Courses();
		
		Dept_ID_Col.setCellValueFactory(new PropertyValueFactory<Department,String>("Dept_ID"));
		Dept_Name_Col.setCellValueFactory(new PropertyValueFactory<Department,String>("Dept_Name"));
		
		Load_Departments();
		
		Batch_Col.setCellValueFactory(new PropertyValueFactory<Department,Short>("Batch"));
		Batch_Dept_ID_Col.setCellValueFactory(new PropertyValueFactory<Department,String>("Dept_ID"));
		
		Load_Batches();
		
		Course_Type_Col.setCellValueFactory(new PropertyValueFactory<>("Course_Type"));
		Type_Description_Col.setCellValueFactory(new PropertyValueFactory<>("Type_Description"));
		CGPA_Consideration_Col.setCellValueFactory(new PropertyValueFactory<>("CGPA_Consideration"));
		
		Load_Batch_Year();
		
		Stu_Grade_Reg_No_Col.setCellValueFactory(new PropertyValueFactory<>("Reg_No"));
		Dept_Stu_Name_Col.setCellValueFactory(new PropertyValueFactory<>("Student_Name"));
		Dept_Course_ID_Col.setCellValueFactory(new PropertyValueFactory<>("Course_ID"));
		Dept_Course_Name_Col.setCellValueFactory(new PropertyValueFactory<>("Course_Name"));
		Dept_Semester_Col.setCellValueFactory(new PropertyValueFactory<>("Semester"));
		Dept_Credit_Col.setCellValueFactory(new PropertyValueFactory<>("Credit"));
		Dept_Grade_Col.setCellValueFactory(new PropertyValueFactory<>("Grade"));
		
		Batch_Year_Choice_Box.getSelectionModel().selectedItemProperty().addListener(
				(obs, oldVal, newVal) -> {
		            if (newVal != null) {
		            	Load_Batch_Dept_ID(newVal);
		            }
		        }
			);
		Batch_Year_Choice_Box1.getSelectionModel().selectedItemProperty().addListener(
				(obs, oldVal, newVal) -> {
		            if (newVal != null) {
		            	Load_Batch_Dept_ID1(newVal);
		            }
		        }
			);
		
		Reg_No_Col.setCellValueFactory(new PropertyValueFactory<>("Reg_No"));
		Stu_Name_Col.setCellValueFactory(new PropertyValueFactory<>("Student_Name"));
		DOB_Col.setCellValueFactory(new PropertyValueFactory<>("DOB"));
		Stu_Dept_Col.setCellValueFactory(new PropertyValueFactory<>("Dept_ID"));
		Stu_Batch_Col.setCellValueFactory(new PropertyValueFactory<>("Batch"));
		Stu_Gender_Col.setCellValueFactory(new PropertyValueFactory<>("Gender"));
		Stu_Semester_Col.setCellValueFactory(new PropertyValueFactory<>("Semester"));
		CGPA_Col.setCellValueFactory(new PropertyValueFactory<>("CGPA"));
		
		Load_Students();
		
		setLabels();
		
		Login_Reg_No_Col.setCellValueFactory(new PropertyValueFactory<>("Reg_No"));
		Login_Stu_Name_Col.setCellValueFactory(new PropertyValueFactory<>("Student_Name"));
		Login_Data_Col.setCellValueFactory(new PropertyValueFactory<>("DOB"));
		Login_Time_Col.setCellValueFactory(new PropertyValueFactory<>("Dept_ID"));
		
		Refresh_Login_Table();
		
		CGPA_Reg_No_Col.setCellValueFactory(new PropertyValueFactory<>("Reg_No"));
		Stu_Sem_Col.setCellValueFactory(new PropertyValueFactory<>("Semester"));
		Stu_GPA_Col.setCellValueFactory(new PropertyValueFactory<>("GPA"));
		Stu_CGPA_Col.setCellValueFactory(new PropertyValueFactory<>("GPA"));
		Stu_TGP_Col.setCellValueFactory(new PropertyValueFactory<>("Tot_Grade_Points"));
		Stu_TCP_Col.setCellValueFactory(new PropertyValueFactory<>("Tot_Credits"));
	}
	
	@FXML
	private void setLabels() {
		try {
			Course_Label.setText(DBObj.Load_No_Courses());
			Dept_Label.setText(DBObj.Load_No_Dept());
			Batch_Label.setText(DBObj.Load_No_Batch());
			Student_Label.setText(DBObj.Load_No_Students());
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Dashboard Loading failed");
			alt.setContentText("Please Restart the Application");
			alt.show();
			return;
		}
	}
	
	@FXML
	private void Load_Dashboard_Pane() {
		this.Dashboard_Pane.setVisible(true);
		this.Courses_Pane.setVisible(false);
		this.Departments_Pane.setVisible(false);
		this.Students_Pane.setVisible(false);
		this.Students_CGPA_Pane.setVisible(false);
	}
	
	@FXML
	private void Load_Course_Pane() {
		this.Dashboard_Pane.setVisible(false);
		this.Courses_Pane.setVisible(true);
		this.Departments_Pane.setVisible(false);
		this.Students_Pane.setVisible(false);
		this.Students_CGPA_Pane.setVisible(false);
	}
	
	@FXML
	private void Load_Departments_Pane() {
		this.Dashboard_Pane.setVisible(false);
		this.Courses_Pane.setVisible(false);
		this.Departments_Pane.setVisible(true);
		this.Students_Pane.setVisible(false);
		this.Students_CGPA_Pane.setVisible(false);
	}

	@FXML
	private void Load_Students_Pane() {
		this.Dashboard_Pane.setVisible(false);
		this.Courses_Pane.setVisible(false);
		this.Departments_Pane.setVisible(false);
		this.Students_Pane.setVisible(true);
		this.Students_CGPA_Pane.setVisible(false);
	}
	
	@FXML
	private void Load_Students_CGPA_Pane() {
		this.Dashboard_Pane.setVisible(false);
		this.Courses_Pane.setVisible(false);
		this.Departments_Pane.setVisible(false);
		this.Students_Pane.setVisible(false);
		this.Students_CGPA_Pane.setVisible(true);
	}
	
	ObservableList<Course> Course_List;
	private void Load_Courses() {
		try {
			Course_List = FXCollections.observableArrayList();
			Course_List.setAll(DBObj.Load_Courses());
			Course_Table.setItems(Course_List);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Courses are not Loading!");
			alt.show();
			return;
		}
	}
	
	ObservableList<Department> Dept_List;
	private void Load_Departments() {
		try {
			Dept_List = FXCollections.observableArrayList();
			Dept_List.setAll(DBObj.Load_Departments());
			Department_Table.setItems(Dept_List);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Departments are not Loading!");
			alt.show();
			return;
		}
	}
	
	ObservableList<Department> Batch_List;
	private void Load_Batches() {
		try {
			Batch_List = FXCollections.observableArrayList();
			Batch_List.setAll(DBObj.Load_Batches());
			Batch_Table.setItems(Batch_List);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Batches are not Loading!");
			alt.show();
			return;
		}
	}
	
	ObservableList<Student> Student_List;
	private void Load_Students() {
		Student_List = FXCollections.observableArrayList();
		try {
			Student_List.setAll(DBObj.Load_Students());
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Students are not Loading!");
			alt.show();
			return;
		}
		Student_Table.setItems(Student_List);
	}
	
	ObservableList<Course> Course_Type_List;
	@FXML
	private void Load_Course_Type_Table() {
		String Batch = Batch_Year_Choice_Box.getSelectionModel().getSelectedItem();
		String Dept_ID = Batch_Dept_ID_Choice_Box.getSelectionModel().getSelectedItem();
		
		if(Batch_Year_Choice_Box.getSelectionModel().isEmpty() || Batch_Dept_ID_Choice_Box.getSelectionModel().isEmpty()) {
			return;
		}
		Course_Type_List = FXCollections.observableArrayList();
		try {
			Course_Type_List.setAll(DBObj.Load_Course_Type_Table(Dept_ID, Batch));
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Course types are not Loading!");
			alt.show();
			return;
		}
		Course_Type_Table.setItems(Course_Type_List);
	}
	
	ObservableList<StudentCourse> Student_Grade_List;
	@FXML
	private void Load_Student_Grades_Tables() {
		String Batch = Batch_Year_Choice_Box1.getSelectionModel().getSelectedItem();
		String Dept_ID = Batch_Dept_ID_Choice_Box1.getSelectionModel().getSelectedItem();
		
		if(Batch_Year_Choice_Box1.getSelectionModel().isEmpty() || Batch_Dept_ID_Choice_Box1.getSelectionModel().isEmpty()) {
			return;
		}
		Student_Grade_List = FXCollections.observableArrayList();
		
		try {
			Student_Grade_List.setAll(DBObj.Load_Student_Grade_Table(Dept_ID,Batch));
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Stydent Grdes are not Loading!");
			alt.show();
			return;
		}
		Dept_Stu_Grades_Table.setItems(Student_Grade_List);
	}
	
	public void Refresh_Course_Table() {
		Course_List.clear();
		Course_Table.getItems().clear();
		try {
			Course_List.setAll(DBObj.Load_Courses());
			Course_Table.setItems(Course_List);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Refresh Failed");
			alt.setContentText("Please Restart the applicatio!");
			alt.show();
			return;
		}
	}
	
	public void Refresh_Student_Table() {
		Student_List.clear();
		Student_Table.getItems().clear();
		try {
			Student_List.setAll(DBObj.Load_Students());
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Refresh Failed");
			alt.setContentText("Please Restart the applicatio!");
			alt.show();
			return;
		}
		Student_Table.setItems(Student_List);
	}
	
	ObservableList<Student> Users_List;
	public void Refresh_Login_Table() {
		Users_List = FXCollections.observableArrayList();
		try {
			Users_List.setAll(DBObj.Load_Login_Users());
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Refresh Failed");
			alt.setContentText("Please Restart the applicatio!");
			alt.show();
			return;
		}
		Login_Table.setItems(Users_List);
	}
	
	DepartmentCoursesFXMLController controller;
	@FXML
	private void Load_Dept_Courses() {
		String Batch = Batch_Year_Choice_Box.getSelectionModel().getSelectedItem();
		String Dept_ID = Batch_Dept_ID_Choice_Box.getSelectionModel().getSelectedItem();
		
		if(Batch_Year_Choice_Box.getSelectionModel().isEmpty() || Batch_Dept_ID_Choice_Box.getSelectionModel().isEmpty()) {
			return;
		}
		
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/FrontEnd/DepartmentCourses.FXML"));
			Parent root = loader.load();
			
			controller = loader.getController();
			controller.setController(this, DBObj, Dept_ID, Batch);
			controller.Load_Data();
			
			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			stage.setTitle("Department Courses");
			stage.setResizable(false);
			stage.show();
		} catch(IOException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("FXML Loading Failed");
			alt.setContentText("File path may be Changed!");
			alt.show();
			return;
		}
	}
	
	ObservableList<Student> Stu_CGPA_List;
	@FXML
	private void Load_Student_CGPA_Table() {
		Stu_CGPA_List = FXCollections.observableArrayList();
		
		if(Batch_Year_Choice_Box1.getSelectionModel().isEmpty() || Batch_Dept_ID_Choice_Box1.getSelectionModel().isEmpty()) {
			return;
		}
		String Batch = this.Batch_Year_Choice_Box1.getSelectionModel().getSelectedItem();
		String Dept = this.Batch_Dept_ID_Choice_Box1.getSelectionModel().getSelectedItem();
		try {
			Stu_CGPA_List.setAll(DBObj.Load_Student_CGPA_Table(Dept, Batch));
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Studenr CGPA loading failed!");
			alt.show();
			return;
		}
		Student_CGPA_Table.setItems(Stu_CGPA_List);
	}
	
	public void Refresh_Department_Table() {
		Dept_List.clear();
		Department_Table.getItems().clear();
		try {
			Dept_List.setAll(DBObj.Load_Departments());
			Department_Table.setItems(Dept_List);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Refresh Failed");
			alt.setContentText("Please Restart the applicatio!");
			alt.show();
			return;
		}
	}
	
	public void Refresh_Batch_Table() {
		Batch_List.clear();
		Batch_Table.getItems().clear();
		try {
			Batch_List.setAll(DBObj.Load_Batches());
			Batch_Table.setItems(Batch_List);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Refresh Failed");
			alt.setContentText("Please Restart the applicatio!");
			alt.show();
			return;
		}
	}
	
	public void Refresh_Course_Type_Table(String Dept_ID,String Batch) {
		Course_Type_List = FXCollections.observableArrayList();
		Course_Type_List.clear();
		Course_Type_Table.getItems().clear();
		try {
			Course_Type_List.setAll(DBObj.Load_Course_Type_Table(Dept_ID, Batch));
			Course_Type_Table.setItems(Course_Type_List);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Refresh Failed");
			alt.setContentText("Please Restart the applicatio!");
			alt.show();
			return;
		}
	}
	
	public void Refresh_Dept_Course_Table() {
		if(controller != null) {
			controller.Refresh_Dept_Course_Table();
		}
	}
	
	@FXML
	private void Load_AddCourseFXML(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/FrontEnd/AddCourse.FXML"));
	        Parent root = loader.load();

	        AddCourseFXMLController controller = loader.getController();
	        controller.setController(this,DBObj);
	        
	        Stage stage = new Stage();
	        stage.setScene(new Scene(root));
	        stage.setTitle("Add new Course");
	        stage.setResizable(false);
	        stage.show();
		} catch (IOException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("FXML Loading Failed");
			alt.setContentText("File path may be Changed!");
			alt.show();
			return;
		}
	}
	
	@FXML
	private void Load_AddDepartmentFXML(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/FrontEnd/AddDepartment.FXML"));
			Parent root = loader.load();
			
			AddDepartmentFXMLController controller = loader.getController();
			controller.setControllers(this, DBObj);
			
			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			stage.setTitle("Add new Department");
			stage.setResizable(false);
			stage.show();
		} catch(IOException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("FXML Loading Failed");
			alt.setContentText("File path may be Changed!");
			alt.show();
			return;
		}
	}
	
	@FXML
	private void Load_AddBatchFXML(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/FrontEnd/AddBatch.FXML"));
			Parent root = loader.load();
			
			AddBatchFXMLController controller = loader.getController();
			controller.setControllers(this, DBObj);

			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			stage.setTitle("Add new Batch");
			stage.setResizable(false);
			stage.show();
		} catch(IOException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("FXML Loading Failed");
			alt.setContentText("File path may be Changed!");
			alt.show();
			return;
		}	
	}
	
	@FXML
	private void Load_AddCourseTypeFXML(ActionEvent event) {
		
		String Batch = Batch_Year_Choice_Box.getSelectionModel().getSelectedItem();
		String Dept_ID = Batch_Dept_ID_Choice_Box.getSelectionModel().getSelectedItem();
		
		if(Batch_Year_Choice_Box.getSelectionModel().isEmpty() || Batch_Dept_ID_Choice_Box.getSelectionModel().isEmpty()) {
			return;
		}
		
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/FrontEnd/AddCourseType.FXML"));
			Parent root = loader.load();
			
			AddCourseTypeFXMLController controller = loader.getController();
			controller.setController(this,DBObj,Dept_ID,Batch);
			
			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			stage.setTitle("Add new Course Type");
			stage.setResizable(false);
			stage.show();
		} catch(IOException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("FXML Loading Failed");
			alt.setContentText("File path may be Changed!");
			alt.show();
			return;
		}
	}
	
	@FXML
	private void Load_Add_StudentFXML(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/application/FrontEnd/EnrollStudent.FXML"));
			Parent root = loader.load();
			EnrollStudentController controller = loader.getController();
			controller.setControllers(this, DBObj);
			
			Stage stage = new Stage();
			stage.setScene(new Scene(root));
			stage.setTitle("Add new Course Type");
			stage.setResizable(false);
			stage.show();
		} catch (IOException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("FXML Loading Failed");
			alt.setContentText("File path may be Changed!");
			alt.show();
			return;
		}
	}
	
	ObservableList<String> Batch_Year_List;
	void Load_Batch_Year() {
		Batch_Dept_ID_Choice_Box.getSelectionModel().clearSelection();
		Batch_Dept_ID_Choice_Box1.getSelectionModel().clearSelection();
		Batch_Year_List = FXCollections.observableArrayList();
		Batch_Dept_ID_List1 = FXCollections.observableArrayList();
		try {
			Batch_Year_List.setAll(DBObj.Load_Batch_Year());
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Batches are not Loading!");
			alt.show();
			return;
		}
		Batch_Year_Choice_Box.setItems(Batch_Year_List);
		Batch_Year_Choice_Box1.setItems(Batch_Year_List);
	}
	
	ObservableList<String> Batch_Dept_ID_List;
	private void Load_Batch_Dept_ID(String Batch) {
		Batch_Dept_ID_List = FXCollections.observableArrayList();
		try {
			Batch_Dept_ID_List.setAll(DBObj.Load_DeptID_List(Batch));		
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Dept IDs are not Loading!");
			alt.show();
			return;
		}
		Batch_Dept_ID_Choice_Box.setItems(Batch_Dept_ID_List);
	}
	
	ObservableList<String> Batch_Dept_ID_List1;
	private void Load_Batch_Dept_ID1(String Batch) {
		Batch_Dept_ID_List1 = FXCollections.observableArrayList();
		try {
			Batch_Dept_ID_List1.setAll(DBObj.Load_DeptID_List(Batch));		
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Batches are not Loading!");
			alt.show();
			return;
		}
		Batch_Dept_ID_Choice_Box1.setItems(Batch_Dept_ID_List1);
	}
	
	@FXML
	private void Delete_Department() {
		Department dept =  Department_Table.getSelectionModel().getSelectedItem();
		if(dept == null) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("No Department is Selected");
			alt.setContentText("Please Select any Department in the Table");
			alt.show();
			return;
		}
		String Dept_ID = dept.getDept_ID();
		try {
			DBObj.Delete_Department(Dept_ID);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Selected Department can't  be Deleted");
			alt.setContentText("Aleady a Batch is Having this Department so can't Delete this Department");
			alt.show();
		}
		Refresh_Department_Table();
	}
	
	@FXML
	private void Delete_Course() {
		Course course = Course_Table.getSelectionModel().getSelectedItem();
		if(course == null) {
			Alert alt = new Alert(AlertType.INFORMATION);
			alt.setHeaderText("No Course is Selected");
			alt.setContentText("Please Select any Course in the Table");
			alt.show();
			return;
		}
		String Course_ID = course.getCourse_ID();
		try {
			DBObj.Delete_Course(Course_ID);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Delete Operation can't Possible");
			alt.setContentText("This may have an reference");
			alt.show();
			return;
		}
		Refresh_Course_Table();
	}
	
	@FXML
	private void Delete_Course_Type() {
		Course C_Type = Course_Type_Table.getSelectionModel().getSelectedItem();
		if(C_Type == null) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("No CourseType is Selected");
			alt.setContentText("Please Select any Course Type in the Table");
			alt.show();
			return;
		}
		
		if(Batch_Year_Choice_Box.getSelectionModel().isEmpty()  || Batch_Dept_ID_Choice_Box.getSelectionModel().isEmpty()) {
			return;
		}
		String Dept_ID = Batch_Dept_ID_Choice_Box.getSelectionModel().getSelectedItem();
		String Batch = Batch_Year_Choice_Box.getSelectionModel().getSelectedItem();
		String Course_Type = C_Type.getCourse_Type();
		try {
			DBObj.Delete_Course_Type(Dept_ID,Batch, Course_Type);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Selected Course Type can't  be Deleted");
			alt.setContentText("This Course Type Already Have an Reference for a Course");
			alt.show();
		}
		Refresh_Course_Type_Table(Dept_ID, Batch);
	}
	
	@FXML
	private void Delete_Batch() {
		Department batch = Batch_Table.getSelectionModel().getSelectedItem();
		if(batch == null) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("No Batch is Selected");
			alt.setContentText("Please Select any Batch Type in the Table");
			alt.show();
			return;
		}
		
		String Batch = String.valueOf(batch.getBatch());
		String Dept_ID = batch.getDept_ID();
		
		try {
			DBObj.Delete_Batch(Dept_ID, Batch);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Delete Operation can't Possible");
			alt.setContentText("This may have an reference");
			alt.show();
			return;
		}
		try {
			DBObj.Drop_Table(Dept_ID+Batch+"_Stu_CGPA_Table");
			DBObj.Drop_Table(Dept_ID+Batch+"_Student_Grades");
			DBObj.Drop_Table(Dept_ID+Batch+"_Courses");
			DBObj.Drop_Table(Dept_ID+Batch+"_CourseTypes");
			DBObj.Delete_Student(Dept_ID, Batch);
		} catch(SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Delete Operation can't Possible");
			alt.setContentText("This may have an reference");
			alt.show();
			return;
		}
		this.Refresh_Batch_Table();
		if(Dept_Stu_Grades_Table != null & Student_Grade_List != null) {
			Dept_Stu_Grades_Table.getItems().clear();
			Student_Grade_List.clear();
		}
		if(Course_Type_Table != null && Course_Type_List != null) {
			Course_Type_Table.getItems().clear();
			Course_Type_List.clear();
		}
		Load_Batch_Year();	
		this.Refresh_Student_Table();
	}
	
	@FXML
	private void Clear_Dept_Table_Selection() {
		this.Clear_Selection(Department_Table);
	}
	
	@FXML
	private void Clear_Course_Type_Selection() {
		this.Clear_Selection(Course_Type_Table);
	}
	
	@FXML
	private void Clear_Batch_Table_Selection() {
		this.Clear_Selection(Batch_Table);
	}
	
	@FXML
	private void Clear_Student_Grade_Table_Selection() {
		this.Clear_Selection(Dept_Stu_Grades_Table);
	}
	
	@FXML
	private void Clear_Course_Table_Selection() {
		this.Clear_Selection(Course_Table);
	}
	
	@FXML
	private void Clear_Student_CGPA_Table_Selection() {
		Clear_Table(this.Student_CGPA_Table);
	}
	
	public void Clear_Course_Type_Table() {
		Clear_Table(this.Course_Type_Table);
	}
	
	public void Clear_Student_Grade_Table(){
		Clear_Table(this.Dept_Stu_Grades_Table);
	}
	
	public void Clear_Selection(TableView<?> TableObj) {
		TableObj.getSelectionModel().clearSelection();
	}
	
	public void Clear_Table(TableView<?> TableObj) {
		TableObj.getItems().clear();
	}
	
	@FXML
	private void Exit(ActionEvent event) {
		Node node = (Node) event.getSource();
		Stage stage = (Stage) node.getScene().getWindow();
		stage.close();
	}
}
