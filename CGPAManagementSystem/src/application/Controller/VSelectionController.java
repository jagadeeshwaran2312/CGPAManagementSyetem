package application.Controller;

import java.util.List;
import java.util.function.Consumer;

import application.BackEnd.DBController;
import application.Controller.Entities.Course;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;

public class VSelectionController {

    @FXML private VBox V_List_Box;

    private DBController db;
    private String dept, batch;
    private short sem;

    private Consumer<List<Course>> callback;

    public void load(List<String> vTypes,
                     String dept,
                     String batch,
                     short sem,
                     DBController db,
                     Consumer<List<Course>> callback) {

        this.dept = dept;
        this.batch = batch;
        this.sem = sem;
        this.db = db;
        this.callback = callback;

        ToggleGroup group = new ToggleGroup();

        try {
            for (String type : vTypes) {

                RadioButton rb = new RadioButton(type);
                rb.setToggleGroup(group);
                rb.setUserData(type);

                V_List_Box.getChildren().add(rb);
            }
        } catch(Exception e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Loading Failed");
			alt.setContentText("Course is not Loading, Please Reload");
			alt.show();
			return;
        }

        group.selectedToggleProperty().addListener((a,b,c) -> {
            if(c != null) {
                String selectedType = c.getUserData().toString();
                try {
                    List<Course> courses =
                        db.Get_Courses_By_Type(dept,batch,selectedType,sem);

                    callback.accept(courses);

                    close();
                } catch(Exception e) {
                	Alert alt = new Alert(AlertType.ERROR);
					alt.setHeaderText("Loading Failed");
					alt.setContentText("Vertical Courses is not Loading");
					alt.show();
					return;
                }
            }
        });
    }

    @FXML
    private void confirm() {
        close();
    }

    private void close() {
        V_List_Box.getScene().getWindow().hide();
    }
}
