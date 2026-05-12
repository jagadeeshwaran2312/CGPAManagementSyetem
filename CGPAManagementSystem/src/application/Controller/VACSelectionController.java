package application.Controller;

import java.util.List;
import java.util.function.Consumer;
import application.Controller.Entities.Course;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;

public class VACSelectionController {

    @FXML private VBox VAC_Box;

    private Consumer<Course> callback;

    private ToggleGroup group = new ToggleGroup();

    public void load(List<Course> courses, Consumer<Course> callback) {

        this.callback = callback;

        for (Course c : courses) {

            RadioButton rb = new RadioButton(c.getCourse_ID() + " - " + c.getCourse_Name());
            rb.setToggleGroup(group);
            rb.setUserData(c);

            VAC_Box.getChildren().add(rb);
        }
    }

    @FXML
    private void confirm() {

        if(group.getSelectedToggle() != null) {
            callback.accept((Course) group.getSelectedToggle().getUserData());
        }

        VAC_Box.getScene().getWindow().hide();
    }
    
    
}