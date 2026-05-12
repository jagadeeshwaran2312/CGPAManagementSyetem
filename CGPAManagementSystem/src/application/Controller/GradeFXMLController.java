package application.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;

public class GradeFXMLController {

	@FXML
	private Label Course_ID_Label,Course_Name_Label,Course_Type_Label,Course_Sem_Label,Course_Credit_Label;
	
	@FXML
	private ToggleButton O_Btn,AP_Btn,A_Btn,BP_Btn,B_Btn,C_Btn,U_Btn;
	
	public ToggleGroup group;
	
    public String getCourseID() {
        return Course_ID_Label.getText();
    }

    public String getGrade() {

        if (group.getSelectedToggle() == null) return null;

        ToggleButton selected = (ToggleButton) group.getSelectedToggle();

        switch (selected.getId()) {
            case "O_Btn": return "O";
            case "AP_Btn": return "A+";
            case "A_Btn": return "A";
            case "BP_Btn": return "B+";
            case "B_Btn": return "B";
            case "C_Btn": return "C";
            case "U_Btn": return "U";
            default: return null;
        }
    }
	
	private void applyToggleStyle(ToggleButton btn) {

	    String normalStyle = "-fx-background-radius: 50; " +
	                         "-fx-border-radius: 50; " +
	                         "-fx-background-color: transparent; " +
	                         "-fx-border-color: #4F46E5; " +
	                         "-fx-text-fill: #4F46E5;";

	    String selectedStyle = "-fx-background-radius: 50; " +
	                           "-fx-border-radius: 50; " +
	                           "-fx-background-color: #045420; " +
	                           "-fx-border-color: #045420; " +
	                           "-fx-text-fill: white;";

	    btn.setStyle(normalStyle);

	    btn.selectedProperty().addListener((obs, oldVal, isSelected) -> {
	        if (isSelected) {
	            btn.setStyle(selectedStyle);
	        } else {
	            btn.setStyle(normalStyle);
	        }
	    });
	}
	
	@FXML
	private void initialize() {
		group = new ToggleGroup();
		O_Btn.setToggleGroup(group);
		AP_Btn.setToggleGroup(group);
		A_Btn.setToggleGroup(group);
		BP_Btn.setToggleGroup(group);
		B_Btn.setToggleGroup(group);
		C_Btn.setToggleGroup(group);
		U_Btn.setToggleGroup(group);
		
		applyToggleStyle(O_Btn);
		applyToggleStyle(AP_Btn);
		applyToggleStyle(A_Btn);
		applyToggleStyle(BP_Btn);
		applyToggleStyle(B_Btn);
		applyToggleStyle(C_Btn);
		applyToggleStyle(U_Btn);
	}
	
	public void setCourseCredentials(String Course_ID,String Course_Name,String Course_Type,String Sem,String Credit) {
		Course_ID_Label.setText(Course_ID);
		Course_Name_Label.setText(Course_Name);
		Course_Type_Label.setText(Course_Type);
		Course_Sem_Label.setText(Sem);
		Course_Credit_Label.setText(Credit);
	}
	
	public void setSelectedGrade(String grade) {

	    if (grade == null) return;

	    switch (grade) {
	        case "O":  group.selectToggle(O_Btn); break;
	        case "A+": group.selectToggle(AP_Btn); break;
	        case "A":  group.selectToggle(A_Btn); break;
	        case "B+": group.selectToggle(BP_Btn); break;
	        case "B":  group.selectToggle(B_Btn); break;
	        case "C":  group.selectToggle(C_Btn); break;
	        case "U":  group.selectToggle(U_Btn); break;
	    }
	}
	
	public String getCourseType() {
	    return Course_Type_Label.getText();
	}
}
