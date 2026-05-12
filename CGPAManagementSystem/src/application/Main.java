package application;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;
import application.BackEnd.DBController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static DBController db;

    @Override
    public void start(Stage primaryStage) throws Exception {

        File config = new File("config.properties");

        Parent root;

        if (!config.exists()) {

            root = FXMLLoader.load(
                    getClass().getResource("/application/FrontEnd/DBSetup.fxml"));

        }

        else {

            Properties prop = new Properties();

            FileInputStream fis = new FileInputStream(config);
            prop.load(fis);
            fis.close();

            String dbName = prop.getProperty("dbName");
            String username = prop.getProperty("username");
            String password = prop.getProperty("password");

            DBController.Setup(dbName, username, password);

            db = DBController.EStablishConnection();

            root = FXMLLoader.load(
                    getClass().getResource("/application/FrontEnd/Login.fxml"));
        }

        Scene scene = new Scene(root);

        primaryStage.setScene(scene);
        primaryStage.setFullScreen(false);
        primaryStage.setTitle("CGPA Management System");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}