package application.Controller;

import java.io.IOException;
import java.sql.SQLException;

import application.BackEnd.DBController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

public class LoginFXMLController {
	
    @FXML
    private TextField Login_ID_Field;

    @FXML
    private PasswordField Password_Field;

    @FXML
    private RadioButton Admin_Radio_Btn, Student_Radio_Btn;

    private ToggleGroup grp;

    @FXML
    public void initialize() {
        grp = new ToggleGroup();
        Admin_Radio_Btn.setToggleGroup(grp);
        Student_Radio_Btn.setToggleGroup(grp);
    }

    @FXML
    void Login(ActionEvent event) {

        String Login_ID = Login_ID_Field.getText();
        String Password = Password_Field.getText();

        if (Login_ID.isEmpty() || Password.isEmpty()) {
            Alert alt = new Alert(AlertType.WARNING);
            alt.setHeaderText("Invalid Login");
            alt.setContentText("Enter both Login ID and Password");
            alt.show();
            return;
        }

        if (!Admin_Radio_Btn.isSelected() && !Student_Radio_Btn.isSelected()) {
            Alert alt = new Alert(AlertType.WARNING);
            alt.setHeaderText("Role not selected");
            alt.setContentText("Please select Admin or Student");
            alt.show();
            return;
        }

        try {
            String fxml = Admin_Radio_Btn.isSelected() ? "/application/FrontEnd/Admin.FXML" : "/application/FrontEnd/Student.FXML";
            if(Student_Radio_Btn.isSelected()) {
            	String Reg_No = Login_ID;
            	String DOB = Password;
            	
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
        		
        		if(Reg_No.length() > 20) {
        			Alert alt = new Alert(AlertType.INFORMATION);
        			alt.setHeaderText("Lenthg Exited");
        			alt.setContentText("Maximum length for Reg no is 20");
        			alt.show();
        			return;
        		}
        		
            	try {
            		DBController.EStablishConnection();
					int count = DBController.Student_Login(Reg_No,DOB);
					if(count != 1) {
						Alert alt = new Alert(AlertType.ERROR);
						alt.setHeaderText("Invalid Login");
						alt.setContentText("Invalid Login ID or Password!");
						alt.show();
						return;
					}
					FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
					Parent root = loader.load();
					StudentFXMLController controller = loader.getController();
					controller.Load_Data(Reg_No);
					controller.Add_Login();
					
					Stage stage = new Stage();
		            stage.setScene(new Scene(root));
		            stage.centerOnScreen();
		            stage.setFullScreen(false);
		            stage.setTitle("Student");
		            stage.show();
		            
		            ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
		            
				} catch (SQLException e) {
					e.printStackTrace();
				}
            }else {
            	if(Login_ID.length() > 20) {
        			Alert alt = new Alert(AlertType.INFORMATION);
        			alt.setHeaderText("Lenthg Exited");
        			alt.setContentText("Maximum length for Login ID is 20");
        			alt.show();
        			return;
        		}
            	
            	if(Password.length() > 20) {
        			Alert alt = new Alert(AlertType.INFORMATION);
        			alt.setHeaderText("Lenthg Exited");
        			alt.setContentText("Maximum length for Password is 20");
        			alt.show();
        			return;
        		}
            	
            	int count = 0;
				try {
					count = DBController.Admin_Login(Login_ID,Password);
				} catch (SQLException e) {
					Alert alt = new Alert(AlertType.WARNING);
					alt.setHeaderText("Login Failed");
					alt.setContentText("Invalid Login ID or Password!");
					alt.show();
					return;
				}
				if(count != 1) {
					Alert alt = new Alert(AlertType.ERROR);
					alt.setHeaderText("Invalid Login");
					alt.setContentText("Invalid Login ID or Password!");
					alt.show();
					return;
				}
				
            Parent root = FXMLLoader.load(getClass().getResource(fxml));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            stage.setFullScreen(false);
            stage.setTitle(Admin_Radio_Btn.isSelected() ? "Admin" : "Student");
            stage.show();
            }

        } catch (IOException e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("FXML Loading Login");
			alt.setContentText("File Path may be Changed!");
			alt.show();
			return;
        }
    }
}