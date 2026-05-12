package application.Controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import application.BackEnd.DBController;
import application.Controller.Entities.Course;
import application.Controller.Entities.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class StudentFXMLController {

    private DBController DBObj;
    private short currentSem;

    @FXML
    private AnchorPane Home_Pane, Course_Enrolled_Pane, GPA_Pane, Report_Pane;

    @FXML
    private TextField Name_Field, Reg_No_Field, Dept_Field, DOB_Field, Batch_Field, Sem_Field, Backlogs_Field, CGPA_Field;

    @FXML
    private ChoiceBox<Short> Semester_Choice_Box,Grade_Sem_Choice_Box,Report_Semester_Choice_Box;
    
    @FXML
    private VBox Vbox_Grade;
    
    @FXML
    private RadioButton Male_Radio_Btn,Female_Radio_Btn;

    @FXML
    private Label CGPA_Tot_Credits_Label,CGPA_Tot_Creditd_Er_Label,CGPA_TGP_Label,GPA_Label,CGPA_Label;
    
    @FXML
    private TableView<Course> Courses_Enrolled_Table;

    @FXML
    private TableColumn<Course, String> Enrolled_Course_ID_Col;

    @FXML
    private TableColumn<Course, String> Enrolled_Course_Name_Col;

    @FXML
    private TableColumn<Course, String> Enrolled_Course_Type_Col;

    @FXML
    private TableColumn<Course, Short> Enrolled_Semester_Col;

    @FXML
    private TableColumn<Course, Float> Enrolled_Credit_Col;
    
    @FXML
    private TableColumn<Course,String> Enrolled_Grade_Col;
    
    
    @FXML
    private TableView<Student> Student_CGPA_Table;
    
    @FXML
    private TableColumn<Student,Byte> Stu_Semester_Col;
    
    @FXML
    private TableColumn<Student,Float> Stu_GPA_Col;
    
    @FXML
    private TableColumn<Student,Float> Stu_CGPA_Col;
    
    @FXML
    private TableColumn<Student,Float> Stu_Grade_Points_Col;
    
    @FXML
    private TableColumn<Student,Float> Stu_Credits_Col;
    
    @FXML
    private TableView<Course> CGPA_Table;
    
    @FXML
    private TableColumn<Course,Short> CGPA_Sem_Col;
    
    @FXML
    private TableColumn<Course,String> CGPA_Course_ID_Col;
    
    @FXML
    private TableColumn<Course,String> CGPA_Course_Name_Col;
    
    @FXML
    private TableColumn<Course,String> CGPA_Grade_Col;
    
    @FXML
    private TableColumn<Course,Float> CGPA_Credits_Col;
    
    @FXML
    private TableColumn<Course,Float> CGPA_GP_Col;
    
    @FXML
    private TableColumn<Course,Float> CGPA_GP_ER_Col;
    
    // ================= INIT =================
    
    @FXML
    private void Exit(ActionEvent event) {
    	Node node = (Node) event.getSource();
    	Stage stage = (Stage) node.getScene().getWindow();
    	stage.close();
    }
    
    @FXML
    private void Refresh_All() {
    	this.Load_Data(this.Reg_No_Field.getText());
    	this.Generate_Report();
    	this.Load_CGPA_Table();
    	this.Load_Enrolled_Courses();
    }

    
    @FXML
    private void Load_Enrolled_Courses() {

        try {

            if (Semester_Choice_Box.getValue() == null) return;

            short sem = Semester_Choice_Box.getValue();

            ObservableList<Course> list =
                    DBObj.Dept_Course_List_For_Grades(
                    		Reg_No_Field.getText(),
                            Dept_Field.getText(),
                            Batch_Field.getText(),
                            String.valueOf(sem)
                    );

            if (list != null) {
                Courses_Enrolled_Table.setItems(list);
            }

        } catch (Exception e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Courses are not Loading!");
			alt.show();
			return;
        }
    }
    
    @FXML
    private void initialize() {
        DBObj = DBController.EStablishConnection();

        Grade_Sem_Choice_Box.setItems(FXCollections.observableArrayList(
                (short) 1, (short) 2, (short) 3, (short) 4,
                (short) 5, (short) 6, (short) 7, (short) 8
        ));
        
        Semester_Choice_Box.setItems(FXCollections.observableArrayList(
                (short) 1, (short) 2, (short) 3, (short) 4,
                (short) 5, (short) 6, (short) 7, (short) 8
        ));
        
        Report_Semester_Choice_Box.setItems(FXCollections.observableArrayList(
                (short) 1, (short) 2, (short) 3, (short) 4,
                (short) 5, (short) 6, (short) 7, (short) 8
        ));
        
        Enrolled_Course_ID_Col.setCellValueFactory(new PropertyValueFactory<>("Course_ID"));
        Enrolled_Course_Name_Col.setCellValueFactory(new PropertyValueFactory<>("Course_Name"));
        Enrolled_Course_Type_Col.setCellValueFactory(new PropertyValueFactory<>("Course_Type"));
        Enrolled_Semester_Col.setCellValueFactory(new PropertyValueFactory<>("Semester"));
        Enrolled_Credit_Col.setCellValueFactory(new PropertyValueFactory<>("Credit"));
        Enrolled_Grade_Col.setCellValueFactory(new PropertyValueFactory<>("Grade"));
        
        Stu_Semester_Col.setCellValueFactory(new PropertyValueFactory<>("Semester"));
        Stu_GPA_Col.setCellValueFactory(new PropertyValueFactory<>("GPA"));
        Stu_CGPA_Col.setCellValueFactory(new PropertyValueFactory<>("CGPA"));
        Stu_Grade_Points_Col.setCellValueFactory(new PropertyValueFactory<>("Tot_Grade_Points"));
        Stu_Credits_Col.setCellValueFactory(new PropertyValueFactory<>("Tot_Credits"));
        
        CGPA_Sem_Col.setCellValueFactory(new PropertyValueFactory<>("Semester"));
        CGPA_Course_ID_Col.setCellValueFactory(new PropertyValueFactory<>("Course_ID"));
        CGPA_Course_Name_Col.setCellValueFactory(new PropertyValueFactory<>("Course_Name"));
        CGPA_Grade_Col.setCellValueFactory(new PropertyValueFactory<>("Grade"));
        CGPA_Credits_Col.setCellValueFactory(new PropertyValueFactory<>("Credit"));
        CGPA_GP_Col.setCellValueFactory(new PropertyValueFactory<>("Grade_Point"));
        CGPA_GP_ER_Col.setCellValueFactory(new PropertyValueFactory<>("TGP"));
    }

    // ================= NAV =================

    @FXML
    private void Load_Home_Pane() { show(Home_Pane); }

    @FXML
    private void Load_Course_Enrolled_Pane() { show(Course_Enrolled_Pane); }

    @FXML
    private void Load_GPA_Pane() { show(GPA_Pane); }

    @FXML
    private void Load_Report_Pane() { show(Report_Pane); }

    private void show(AnchorPane pane) {
        Home_Pane.setVisible(false);
        Course_Enrolled_Pane.setVisible(false);
        GPA_Pane.setVisible(false);
        Report_Pane.setVisible(false);
        pane.setVisible(true);
    }
    
    
    @FXML
    private void Load_Courses_for_GPA() {

    	
    	vacAdded = false;
        try {

            if (Grade_Sem_Choice_Box.getValue() == null) return;

            currentSem = Grade_Sem_Choice_Box.getValue();

            Vbox_Grade.getChildren().clear();
            gradeControllers.clear();

            if (alreadyHasGrades(currentSem)) {

                loadFromDatabaseOnly();
                float GPA = 0;
                try {
        			GPA = Calculate_GPA(String.valueOf(currentSem));
        		} catch (SQLException e) {
        			Alert alt = new Alert(AlertType.ERROR);
        			alt.setHeaderText("GPA Calculation Failed");
        			alt.setContentText("Calculate again");
        			alt.show();
        			return;
        		}
                showAlert("Current Sem GPA","Semester "+currentSem+" GPA : "+String.valueOf(GPA));
                return;
            }

            loadREG();
            loadMC();
            loadV();
            loadVAC();

        } catch (Exception e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("GPA Calculation Failed");
			alt.setContentText("Calculate again");
			alt.show();
			return;
        }

    }
    
    ObservableList<Course> Course_GP_List;
    private void Load_Report_Table(String Reg_No,String Dept_ID,String Batch,short Semester) {
    	if(CGPA_Table != null) {
    		Refresh_Generate_Report_Pane();
    	}
    	Course_GP_List = FXCollections.observableArrayList();
    	try {
			Course_GP_List.setAll(DBObj.Dept_Course_List_For_Grades(Reg_No,Dept_ID,Batch,String.valueOf(Semester)
			));
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Report is not generating!");
			alt.show();
			return;
		}
    	if(Course_GP_List.isEmpty()) {
    		return;
    	}
    	
    	CGPA_Table.setItems(Course_GP_List);
    }
    
    private void Load_Ponits(String Reg_No,String Dept_ID,String Batch,short Semester) {
    	Student Stu = null;
    	float TC = 0.0f;
    	try {
			Stu =  DBObj.Load_Points(Dept_ID, Batch, Reg_No, Semester);
			TC = DBObj.Load_Tot_Credit(Dept_ID, Batch, Reg_No, Semester);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Report is not generating!");
			alt.show();
			return;
		}
    	
    	if(Stu == null || TC == 0.0f) {
    		return;
    	}
    	this.CGPA_Tot_Credits_Label.setText(String.valueOf(TC));
    	this.CGPA_Tot_Creditd_Er_Label.setText(String.valueOf(Stu.getTot_Credits()));
    	this.CGPA_TGP_Label.setText(String.valueOf(Stu.getTot_Grade_Points()));
    	this.GPA_Label.setText(String.valueOf(Stu.getGPA()));
    	this.CGPA_Label.setText(String.valueOf(Stu.getCGPA()));	
    }
    
    private void Refresh_Generate_Report_Pane() {
    	CGPA_Table.getItems().clear();
    	CGPA_Tot_Credits_Label.setText("");
    	CGPA_Tot_Creditd_Er_Label.setText("");
    	CGPA_TGP_Label.setText("");
    	GPA_Label.setText("");
    	CGPA_Label.setText("");
    	
    }
    
    @FXML
    private void Generate_Report() {
    	if(Report_Semester_Choice_Box.getValue() == null) return ;
    	short Semester = Report_Semester_Choice_Box.getValue();
    	String Batch = this.Batch_Field.getText();
    	String Dept_ID = this.Dept_Field.getText();
    	String Reg_No = this.Reg_No_Field.getText();
    	this.Load_Report_Table(Reg_No, Dept_ID, Batch, Semester);
    	this.Load_Ponits(Reg_No, Dept_ID, Batch, Semester);
    }
    
    ObservableList<Student> CGPA_List;
    @FXML
    private void Load_CGPA_Table() {
    	CGPA_List = FXCollections.observableArrayList();
    	try {
			CGPA_List.setAll(DBObj.Load_Stu_CGPA_Table(this.Dept_Field.getText(), this.Batch_Field.getText(), this.Reg_No_Field.getText()));
    	} catch (SQLException e) {
    		Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Table is not Loading!");
			alt.show();
			return;
		}
    	Student_CGPA_Table.setItems(CGPA_List);
    }
    
    private boolean alreadyHasGrades(short sem) throws Exception {

        List<Course> list = DBObj.Dept_Course_List_For_Grades(
                Reg_No_Field.getText(),
                Dept_Field.getText(),
                Batch_Field.getText(),
                String.valueOf(sem)
        );

        return list != null && !list.isEmpty();
    }
    
    private void loadFromDatabaseOnly() throws Exception {

        List<Course> list = DBObj.Dept_Course_List_For_Grades(
                Reg_No_Field.getText(),
                Dept_Field.getText(),
                Batch_Field.getText(),
                String.valueOf(currentSem)
        );

        for (Course c : list) {

            addCourse(c);

            gradeControllers.get(gradeControllers.size() - 1)
                            .setSelectedGrade(c.getGrade());
        }
    }
    
    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // ================= REG =================

    private void loadREG() {
        try {
            List<Course> reg = DBObj.Get_Reg_type(
                    Dept_Field.getText(),
                    Batch_Field.getText(),
                    String.valueOf(currentSem)
            );

            if (reg != null) {
                for (Course c : reg) addCourse(c);
            }

        } catch (Exception e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Regular Courses are not loading!");
			alt.show();
			return;
        }
    }

    // ================= MC =================

    private void loadMC() {
        try {
            List<String> mcTypes = DBObj.Get_MC_Types(
                    Dept_Field.getText(),
                    Batch_Field.getText(),
                    currentSem
            );

            if (mcTypes == null || mcTypes.isEmpty()) return;

            for (String mc : mcTypes) {

                List<Course> courses = DBObj.Get_Courses_By_Type(
                        Dept_Field.getText(),
                        Batch_Field.getText(),
                        mc,
                        currentSem
                );

                if (courses == null || courses.isEmpty()) continue;

                Course selected = showCourseDialog("MC: " + mc, courses);

                if (selected != null) addCourse(selected);
            }

        } catch (Exception e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("MC Courses are not loading!");
			alt.show();
			return;
        }
    }

    // ================= V =================

    private void loadV() {
        try {
            List<String> vTypes = DBObj.Get_V_Types(
                    Dept_Field.getText(),
                    Batch_Field.getText(),
                    currentSem
            );

            if (vTypes == null || vTypes.isEmpty()) return;

            String selectedType = showTypeDialog("Select V Type", vTypes);
            if (selectedType == null) return;

            List<Course> vCourses = DBObj.Get_Courses_By_Type(
                    Dept_Field.getText(),
                    Batch_Field.getText(),
                    selectedType,
                    currentSem
            );

            if (vCourses != null) {
                for (Course c : vCourses) addCourse(c);
            }

        } catch (Exception e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Vertical Courses are not loading!");
			alt.show();
			return;
        }
    }

    // ================= VAC =================

//    private void loadVAC() {
//        try {
//            List<Course> vac = DBObj.Get_VAC_Courses(
//                    Dept_Field.getText(),
//                    Batch_Field.getText(),
//                    currentSem
//            );
//
//            if (vac == null || vac.isEmpty()) return;
//
//            Course selected = showCourseDialog("VAC Selection", vac);
//
//            if (selected != null) addCourse(selected);
//
//        } catch (Exception e) {
//        	Alert alt = new Alert(AlertType.ERROR);
//			alt.setHeaderText("Loading Failed");
//			alt.setContentText("VAC Courses are not loading!");
//			alt.show();
//			return;
//        }
//    }
    
//    private void loadVAC() {
//
//        try {
//
//            List<Course> vacCourses = DBObj.Get_VAC_Courses(
//                    Dept_Field.getText(),
//                    Batch_Field.getText(),
//                    currentSem
//            );
//
//            if (vacCourses == null || vacCourses.isEmpty()) {
//                return;
//            }
//
//            Course selectedCourse =
//                    showCourseDialog("Select VAC Course", vacCourses);
//
//            // User must select one course only
//            if (selectedCourse == null) {
//                return;
//            }
//
//            // Add ONLY selected course
//            addCourse(selectedCourse);
//
//        } catch (Exception e) {
//
//            e.printStackTrace();
//
//            Alert alt = new Alert(AlertType.ERROR);
//
//            alt.setHeaderText("VAC Loading Failed");
//
//            alt.setContentText("Selected VAC course could not be loaded");
//
//            alt.show();
//        }
//    }

//    private void loadVAC() {
//
//        try {
//
//            List<Course> vac = DBObj.Get_VAC_Courses(
//                    Dept_Field.getText(),
//                    Batch_Field.getText(),
//                    currentSem
//            );
//
//            if(vac == null || vac.isEmpty()) {
//                return;
//            }
//
//            Course selected = showCourseDialog("VAC Selection", vac);
//
//            if(selected != null) {
//                addCourse(selected);
//            }
//
//        } catch (Exception e) {
//
//            Alert alt = new Alert(AlertType.ERROR);
//            alt.setHeaderText("Loading Failed");
//            alt.setContentText("VAC Courses are not loading!");
//            alt.show();
//        }
//    }
    
    
    private void loadVAC() {

        try {

            // Prevent multiple VAC inserts
            if (vacAdded) return;

            List<Course> vacCourses = DBObj.Get_VAC_Courses(
                    Dept_Field.getText(),
                    Batch_Field.getText(),
                    currentSem
            );

            if (vacCourses == null || vacCourses.isEmpty()) {
                return;
            }

            Course selectedCourse =
                    showCourseDialog("Select ONE VAC Course", vacCourses);

            if (selectedCourse == null) {
                return;
            }

            // Add ONLY selected VAC course
            addCourse(selectedCourse);

            // Lock VAC so it cannot load again
            vacAdded = true;

        } catch (Exception e) {

            e.printStackTrace();

            Alert alt = new Alert(Alert.AlertType.ERROR);
            alt.setHeaderText("VAC Loading Failed");
            alt.setContentText("Only one VAC course can be selected");
            alt.show();
        }
    }
    
    private boolean vacAdded = false;
    
    private void loadVAC1() {

        try {

            List<Course> vacCourses = DBObj.Get_VAC_Courses(
                    Dept_Field.getText(),
                    Batch_Field.getText(),
                    currentSem
            );

            if(vacCourses == null || vacCourses.isEmpty()) {
                return;
            }

            ChoiceDialog<Course> dialog =
                    new ChoiceDialog<>(vacCourses.get(0), vacCourses);

            dialog.setTitle("VAC Selection");

            dialog.setHeaderText("Select ONE VAC Course");

            dialog.setContentText("Course:");

            Course selectedCourse =
                    dialog.showAndWait().orElse(null);

            if(selectedCourse == null) {
                return;
            }

            // SELECTED COURSE ID
            String selectedCourseID =
                    selectedCourse.getCourse_ID();

            System.out.println(selectedCourseID);

            // ADD ONLY SELECTED COURSE
            addCourse(selectedCourse);

        } catch (Exception e) {

            e.printStackTrace();

            Alert alt = new Alert(AlertType.ERROR);

            alt.setHeaderText("Loading Failed");

            alt.setContentText("VAC Courses are not loading!");

            alt.show();
        }
    }
    // ================= UI ADD =================
//    
//    private void addCourse(Course c) throws Exception {
//
//        FXMLLoader loader = new FXMLLoader(
//                getClass().getResource("/application/FrontEnd/Grade.fxml")
//        );
//
//        VBox card = loader.load();
//
//        GradeFXMLController controller = loader.getController();
//
//        controller.setCourseCredentials(
//                c.getCourse_ID(),
//                c.getCourse_Name(),
//                c.getCourse_Type(),
//                String.valueOf(c.getSemester()),
//                String.valueOf(c.getCredit())
//        );
//
//        Vbox_Grade.getChildren().add(card);
//
//        gradeControllers.add(controller);
//    }
//    private void addCourse(Course c) throws Exception {
//
//        // Prevent duplicate course loading
//        for (GradeFXMLController gc : gradeControllers) {
//
//            if (gc.getCourseID().equals(c.getCourse_ID())) {
//                return;
//            }
//        }
//
//        FXMLLoader loader = new FXMLLoader(
//                getClass().getResource("/application/FrontEnd/Grade.fxml")
//        );
//
//        VBox card = loader.load();
//
//        GradeFXMLController controller = loader.getController();
//
//        controller.setCourseCredentials(
//                c.getCourse_ID(),
//                c.getCourse_Name(),
//                c.getCourse_Type(),
//                String.valueOf(c.getSemester()),
//                String.valueOf(c.getCredit())
//        );
//
//        Vbox_Grade.getChildren().add(card);
//
//        gradeControllers.add(controller);
//    }

    

    private void addCourse(Course c) throws Exception {

        // Prevent duplicate course cards
        for (GradeFXMLController gc : gradeControllers) {

            if (gc.getCourseID().equals(c.getCourse_ID())) {
                return;
            }
        }

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/application/FrontEnd/Grade.fxml")
        );

        VBox card = loader.load();

        GradeFXMLController controller = loader.getController();

        controller.setCourseCredentials(
                c.getCourse_ID(),
                c.getCourse_Name(),
                c.getCourse_Type(),
                String.valueOf(c.getSemester()),
                String.valueOf(c.getCredit())
        );

        Vbox_Grade.getChildren().add(card);

        gradeControllers.add(controller);
    }

    // ================= SAFE DIALOGS =================

//    private Course showCourseDialog(String title, List<Course> list) {
//
//        if (list == null || list.isEmpty()) return null;
//
//        Dialog<Course> dialog = new Dialog<>();
//        dialog.setTitle(title);
//        dialog.setHeaderText("Selection required");
//
//        dialog.initModality(Modality.APPLICATION_MODAL);
//
//        ChoiceBox<Course> box = new ChoiceBox<>();
//        box.getItems().addAll(list);
//
//        dialog.getDialogPane().setContent(box);
//
//        ButtonType ok = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
//        dialog.getDialogPane().getButtonTypes().add(ok);
//
//        // Disable OK until selected
//        Button okBtn = (Button) dialog.getDialogPane().lookupButton(ok);
//        okBtn.setDisable(true);
//
//        box.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
//            okBtn.setDisable(n == null);
//        });
//
//        dialog.getDialogPane().sceneProperty().addListener((obs, oldScene, newScene) -> {
//            if (newScene != null) {
//                newScene.getWindow().setOnCloseRequest(e -> {
//                    if (box.getValue() == null) {
//                        e.consume();
//                    }
//                });
//            }
//        });
//
//        dialog.setResultConverter(btn -> {
//            if (btn == ok) return box.getValue();
//            return null;
//        });
//
//        return dialog.showAndWait().orElse(null);
//    }
//    private Course showCourseDialog(String title, List<Course> list) {
//
//        if (list == null || list.isEmpty()) {
//            return null;
//        }
//
//        ChoiceDialog<Course> dialog =
//                new ChoiceDialog<>(list.get(0), list);
//
//        dialog.setTitle(title);
//
//        dialog.setHeaderText("Select ONE Course");
//
//        dialog.setContentText("Course:");
//
//        return dialog.showAndWait().orElse(null);
//    }

    private Course showCourseDialog(String title, List<Course> list) {

        if(list == null || list.isEmpty()) {
            return null;
        }

        ChoiceDialog<Course> dialog =
                new ChoiceDialog<>(list.get(0), list);

        dialog.setTitle(title);

        dialog.setHeaderText("Select ONE Course");

        dialog.setContentText("Course:");

        return dialog.showAndWait().orElse(null);
    }
    
    private String showTypeDialog(String title, List<String> list) {

        if (list == null || list.isEmpty()) return null;

        ChoiceDialog<String> dialog = new ChoiceDialog<>(list.get(0), list);
        dialog.setTitle(title);
        dialog.setHeaderText("You MUST select an option");

        dialog.getDialogPane().getButtonTypes().remove(ButtonType.CANCEL);

        dialog.setOnCloseRequest(event -> {

            if (dialog.getSelectedItem() == null) {
                event.consume();
            }
        });

        dialog.setResultConverter(button -> {
            if (button == ButtonType.OK) {
                return dialog.getSelectedItem();
            }
            return null;
        });

        return dialog.showAndWait().orElse(null);
    }

    // ================= LOAD STUDENT =================

    public void Load_Data(String Reg_No) {
        try {
            var st = DBObj.Load_Student(Reg_No);
            if (st == null) return;

            Name_Field.setText(st.getStudent_Name());
            Reg_No_Field.setText(String.valueOf(st.getReg_No()));
            Dept_Field.setText(st.getDept_ID());
            DOB_Field.setText(st.getDOB());
            Batch_Field.setText(String.valueOf(st.getBatch()));
            Sem_Field.setText(String.valueOf(st.getSemester()));
            CGPA_Field.setText(String.valueOf(st.getCGPA()));
            if(st.getGender().equals("Male")) {
				Male_Radio_Btn.setSelected(true);
				Female_Radio_Btn.setDisable(true);
			}

        } catch (Exception e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Setup for Student is failed!");
			alt.show();
			return;
        }
        
        try {
        	Sem_Field.setText(DBObj.Load_Semester(Dept_Field.getText(), Batch_Field.getText(), Reg_No));
        	Backlogs_Field.setText(DBObj.Load_Backlogs(Dept_Field.getText(), Batch_Field.getText(), Reg_No));
            CGPA_Field.setText(DBObj.Load_CGPA(Dept_Field.getText(), Batch_Field.getText(), Reg_No));
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("MC Courses are not loading!");
			alt.show();
			return;
		}
        
//		LocalDate currentDate = LocalDate.now();
//
//		DateTimeFormatter dateFormat =
//		        DateTimeFormatter.ofPattern("yyyy-MM-dd");
//
//		String date = currentDate.format(dateFormat);
//		
//		LocalTime currentTime = LocalTime.now();
//
//		DateTimeFormatter timeFormat =
//		        DateTimeFormatter.ofPattern("HH:mm:ss");
//
//		String time = currentTime.format(timeFormat);
//		
//		try {
//			DBObj.Add_Login(Reg_No, date, time);
//		} catch (SQLException e) {
//			Alert alt = new Alert(AlertType.ERROR);
//			alt.setHeaderText("Login Failed");
//			alt.setContentText("Please login one more time");
//			alt.show();
//			return;
//		}
    }
    
    public void Add_Login() {
    	LocalDate currentDate = LocalDate.now();

		DateTimeFormatter dateFormat =
		        DateTimeFormatter.ofPattern("yyyy-MM-dd");

		String date = currentDate.format(dateFormat);
		
		LocalTime currentTime = LocalTime.now();

		DateTimeFormatter timeFormat =
		        DateTimeFormatter.ofPattern("HH:mm:ss");

		String time = currentTime.format(timeFormat);
		
		try {
			DBObj.Add_Login(Reg_No_Field.getText(), date, time);
		} catch (SQLException e) {
			Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Login Failed");
			alt.setContentText("Please login one more time");
			alt.show();
			return;
		}
    }
    
    private List<GradeFXMLController> gradeControllers = new ArrayList<>();
    
    
//    @FXML
//    private void Save_All_Grades() {
//
//        try {
//
//            for (GradeFXMLController ctrl : gradeControllers) {
//
//                String grade = ctrl.getGrade();
//
//                if (grade == null || grade.isEmpty()) {
//
//                    showAlert("Missing Grade",
//                            "Select grade for course: " + ctrl.getCourseID());
//
//                    return;
//                }
//            }
//
//            for (GradeFXMLController ctrl : gradeControllers) {
//
//                DBObj.Add_Student_Grades(
//                        Dept_Field.getText(),
//                        Batch_Field.getText(),
//                        Reg_No_Field.getText(),
//                        ctrl.getCourseID(),
//                        ctrl.getGrade()
//                );
//            }
//            float GPA = 0;
//            try {
//    			GPA = Calculate_GPA(String.valueOf(currentSem));
//    		} catch (SQLException e) {
//    			Alert alt = new Alert(AlertType.ERROR);
//    			alt.setHeaderText("GPA Calculation Failed");
//    			alt.setContentText("Calculate again");
//    			alt.show();
//    			return;
//    		}
//            showAlert("Current Sem GPA",String.valueOf(GPA));
//            
//            showAlert("Success", "All grades saved successfully");
//
//            Vbox_Grade.getChildren().clear();
//            gradeControllers.clear();
//
//        } catch (Exception e) {
//            showAlert("Error", "Failed to save grades");
//        }
//        
//    }
    
    @FXML
    private void Save_All_Grades() {

        try {

            // Check all grades selected
            for (GradeFXMLController ctrl : gradeControllers) {

                String grade = ctrl.getGrade();

                if (grade == null || grade.isEmpty()) {

                    showAlert(
                            "Missing Grade",
                            "Select grade for course: " + ctrl.getCourseID()
                    );

                    return;
                }
            }

            // Prevent duplicate saves
            Set<String> savedCourses = new HashSet<>();

            Set<String> savedVAC = new HashSet<>();

            for (GradeFXMLController ctrl : gradeControllers) {

                String courseType = ctrl.getCourseType();

                // Prevent multiple VAC saves
                if(courseType.equalsIgnoreCase("VAC")) {

                    if(savedVAC.contains("VAC")) {
                        continue;
                    }

                    savedVAC.add("VAC");
                }

                DBObj.Add_Student_Grades(
                        Dept_Field.getText(),
                        Batch_Field.getText(),
                        Reg_No_Field.getText(),
                        ctrl.getCourseID(),
                        ctrl.getGrade()
                );
            }

            float GPA = Calculate_GPA(String.valueOf(currentSem));

            showAlert(
                    "Current Sem GPA",
                    String.valueOf(GPA)
            );

            showAlert(
                    "Success",
                    "All grades saved successfully"
            );

            Vbox_Grade.getChildren().clear();
            gradeControllers.clear();

        } catch (Exception e) {

            e.printStackTrace();

            showAlert(
                    "Error",
                    "Failed to save grades"
            );
        }
    }
    
    Course[] Stu_Sem_Grade_List;
    private float Calculate_GPA(String Semester) throws SQLException {
    	float Tot_Grade = 0,Tot_Credit = 0,GPA = 0.0f,CGPA = 0.0f;
    	Stu_Sem_Grade_List = new Course[15];
    	Stu_Sem_Grade_List = DBObj.Load_Stu_Sem_Grades(this.Dept_Field.getText(), this.Batch_Field.getText(), this.Reg_No_Field.getText(), Semester);
    	for(Course c : Stu_Sem_Grade_List) {
    		if(c == null)
    			continue;
    		int Grade = Grade_Point(c.getGrade());
    		float Credit = c.getCredit();
    		Tot_Grade += (Grade * Credit);
    		Tot_Credit += Credit;
    	}
    	
    	if(Tot_Credit > 0) {
    		GPA = Tot_Grade/Tot_Credit;
    	}
    	
    	Course[] course = new Course[8];
    	float GP = 0f,Credit = 0f;
    	if(Integer.parseInt(Semester) > 1) {
	    	course = DBObj.Add_CGPA(this.Dept_Field.getText(), this.Batch_Field.getText(), this.Reg_No_Field.getText(), Semester);
	    	for(int i = 0;i<course.length;i++) {
	    		if(course[i] != null) {
		    		GP += course[i].getGrade_Point();
		    		Credit += course[i].getCredit();
	    		}
	    	}
	    	CGPA = (Tot_Grade+GP)/(Tot_Credit+Credit);
    	}
    	else {
    		CGPA = Tot_Grade/Tot_Credit;
    	}
    	
    	DBObj.Add_GPA(this.Dept_Field.getText(), this.Batch_Field.getText(), this.Reg_No_Field.getText(), Semester, GPA, CGPA, Tot_Grade, Tot_Credit);
    	return GPA;
    }
    
    private int Grade_Point(String Grade) {
    	switch(Grade) {
    		case "O":
    			return 10;
    		case "A+":
    			return 9;
    		case "A":
    			return 8;
    		case "B+":
    			return 7;
    		case "B":
    			return 6;
    		case "C":
    			return 5;
    		case "U":
    			return 0;
    		default:
    			return 0;
    	}
    }
}