package application.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import application.BackEnd.DBController;
import application.Controller.Entities.Course;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;

public class MCSelectionController {

    @FXML
    private VBox MC_List_Box;

    private DBController db;
    private String dept, batch;
    private short sem;

    private Consumer<List<Course>> callback;

    private final Map<String, ToggleGroup> groups = new HashMap<>();

    public void loadData(List<String> mcTypes,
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

        try {
            for (String type : mcTypes) {

                Label title = new Label(type);
                title.setStyle("-fx-font-weight:bold; -fx-font-size:14;");

                VBox box = new VBox(5);

                ToggleGroup group = new ToggleGroup();
                groups.put(type, group);

                for (Course c : db.Get_Courses_By_Type(dept, batch, type, sem)) {

                    RadioButton rb = new RadioButton(c.getCourse_ID() + " - " + c.getCourse_Name());
                    rb.setUserData(c);
                    rb.setToggleGroup(group);

                    box.getChildren().add(rb);
                }

                MC_List_Box.getChildren().addAll(title, box);
            }

        } catch (Exception e) {
        	Alert alt = new Alert(AlertType.ERROR);
			alt.setHeaderText("Error occured");
			alt.setContentText("Restart the System");
			alt.show();
			return;
        }
    }

    @FXML
    private void confirmSelection() {

        List<Course> selected = new ArrayList<>();

        for (ToggleGroup g : groups.values()) {
            if (g.getSelectedToggle() != null) {
                selected.add((Course) g.getSelectedToggle().getUserData());
            }
        }

        callback.accept(selected);
        close();
    }

    private void close() {
        MC_List_Box.getScene().getWindow().hide();
    }
}