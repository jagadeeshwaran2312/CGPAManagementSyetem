package application.Controller;

import java.sql.SQLException;

import application.BackEnd.DBController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Side;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class AddDeptCourseFXMLController {

    private String Batch, Dept_ID;
    private AdminFXMLController Admin;
    private DBController db;

    private ObservableList<String> courseList = FXCollections.observableArrayList();
    private ContextMenu suggestionsPopup = new ContextMenu();

    void setControllers(AdminFXMLController Admin, DBController db, String Dept_ID, String Batch) {
        this.Admin = Admin;
        this.db = db;
        this.Dept_ID = Dept_ID;
        this.Batch = Batch;
        loadData();
    }

    @FXML
    private TextField Course_ID_Field;

    @FXML
    private TextField Course_Name_Field;

    @FXML
    private ChoiceBox<Short> Semester_Choice_Box;

    @FXML
    private ChoiceBox<Float> Credit_Choice_Box;

    @FXML
    private ChoiceBox<String> CourseType_Choice_Box;

    @FXML
    private void initialize() {

        Course_Name_Field.setEditable(false);

        Semester_Choice_Box.setItems(FXCollections.observableArrayList(
                (short)1,(short)2,(short)3,(short)4,(short)5,(short)6,(short)7,(short)8
        ));

        Credit_Choice_Box.setItems(FXCollections.observableArrayList(
                0.0f,1.0f,1.5f,2.0f,3.0f,4.0f,10.0f
        ));
    }

    private void loadData() {
        try {
            courseList = db.Load_Course_ID_List();

            Course_ID_Field.textProperty().addListener((obs, oldVal, newVal) -> {

                if (newVal == null || newVal.isEmpty()) {
                    suggestionsPopup.hide();
                    return;
                }

                ObservableList<String> filtered = FXCollections.observableArrayList();

                for (String item : courseList) {
                    if (item.toLowerCase().contains(newVal.toLowerCase())) {
                        filtered.add(item);
                    }
                }

                if (filtered.isEmpty()) {
                    suggestionsPopup.hide();
                    return;
                }

                suggestionsPopup.getItems().clear();

                for (String result : filtered) {
                    MenuItem item = new MenuItem(result);

                    item.setOnAction(e -> {
                        Course_ID_Field.setText(result);
                        suggestionsPopup.hide();
                        Load_Course_Name(result);
                    });

                    suggestionsPopup.getItems().add(item);
                }

                if (!suggestionsPopup.isShowing()) {
                    suggestionsPopup.show(Course_ID_Field, Side.BOTTOM, 0, 0);
                }
            });

            CourseType_Choice_Box.setItems(
                    db.Load_Course_Types_List(Dept_ID, Batch)
            );

        } catch (SQLException e) {
        	Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("List of Course Type is not Loading!");
			alt.show();
			return;
        }
    }

    private void Load_Course_Name(String Course_ID) {
        try {
            Course_Name_Field.setText(
                    db.Load_Course_Name(Course_ID)
            );
        } catch (SQLException e) {
        	Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Course Name is not Loading!");
			alt.show();
			return;
        }
    }
    
    @FXML
    private void Clear() {
    	Course_ID_Field.clear();
    	Course_Name_Field.clear();
    	CourseType_Choice_Box.getSelectionModel().clearSelection();
    	Semester_Choice_Box.getSelectionModel().clearSelection();
    	Credit_Choice_Box.getSelectionModel().clearSelection();
    	Course_ID_Field.requestFocus();
    }
    
    @FXML
    private void Add_New_Dept_Course() {
    	String Course_ID = Course_ID_Field.getText();
    	
    	if(CourseType_Choice_Box.getItems().isEmpty()) {
    		return;
    	}
    	
    	String Course_Type = CourseType_Choice_Box.getSelectionModel().getSelectedItem();
    	
    	if(Course_ID.isEmpty() || CourseType_Choice_Box.getSelectionModel().isEmpty() || Semester_Choice_Box.getSelectionModel().isEmpty() || Credit_Choice_Box.getSelectionModel().isEmpty() ) {
    		return;
    	}
    	
    	short Semester = Semester_Choice_Box.getSelectionModel().getSelectedItem();
    	float Credit = Credit_Choice_Box.getSelectionModel().getSelectedItem();
    	
    	try {
			db.Add_New_Dept_Course(Dept_ID, Batch, Course_ID, Course_Type, Semester, Credit);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Duplicate Entry");
			alt.setContentText("Already this Course is Enrolled to the Department");
			alt.show();
			return;
		}
    	Clear();
    	Admin.Refresh_Dept_Course_Table();
    }
    
}