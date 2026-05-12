package application.Controller;

import java.io.FileOutputStream;
import java.util.Properties;
import application.BackEnd.DBController;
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
import javafx.stage.Stage;

public class DBSetupController {

    @FXML
    private TextField DBNameField;

    @FXML
    private TextField UserField;

    @FXML
    private PasswordField PassField;

    @FXML
    void SetupDatabase(ActionEvent event) {

        try {

            String dbName = DBNameField.getText();
            String username = UserField.getText();
            String password = PassField.getText();

            DBController.Setup(dbName, username, password);

            Main.db = DBController.EStablishConnection();

            Main.db.Create_Required_Table();

            Properties prop = new Properties();

            prop.setProperty("dbName", dbName);
            prop.setProperty("username", username);
            prop.setProperty("password", password);

            FileOutputStream fos = new FileOutputStream("config.properties");

            prop.store(fos, "Database Configuration");

            fos.close();

            Parent root = FXMLLoader.load(
                    getClass().getResource("/application/FrontEnd/AdminSetup.fxml"));

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));

        } catch (Exception e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setHeaderText("Database Setup Failed");

            alert.setContentText("Credentials name may be wrong");
            alert.showAndWait();
            return;
        }
    }
}