package application.Controller;

import application.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class AdminSetupController {

    @FXML
    private TextField AdminIDField;

    @FXML
    private PasswordField PasswordField;

    @FXML
    void CreateAdmin(ActionEvent event) {

        try {

            String id = AdminIDField.getText();

            String pass = PasswordField.getText();
            
            if(id.length() > 20) {
    			Alert alt = new Alert(AlertType.INFORMATION);
    			alt.setHeaderText("Lenthg Exited");
    			alt.setContentText("Maximum length for Login ID is 20");
    			alt.show();
    			return;
    		}
        	
        	if(pass.length() > 20) {
    			Alert alt = new Alert(AlertType.INFORMATION);
    			alt.setHeaderText("Lenthg Exited");
    			alt.setContentText("Maximum length for Password is 20");
    			alt.show();
    			return;
    		}

            Main.db.Add_Admin(id, pass);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setHeaderText("Success");

            alert.setContentText("Admin Created Successfully");

            alert.showAndWait();

            Parent root = FXMLLoader.load(
                    getClass().getResource("/application/FrontEnd/Login.fxml"));

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));

        } catch (Exception e) {

        	Alert alt = new Alert(AlertType.WARNING);
			alt.setHeaderText("Error occured");
			alt.setContentText("Somtheing is Fault in this Setup, Please Restart the System");
			alt.show();
			return;
        }
    }
}