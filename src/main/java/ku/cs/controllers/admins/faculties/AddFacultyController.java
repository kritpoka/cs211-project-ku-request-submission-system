package ku.cs.controllers.admins.faculties;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.services.Modal;
import ku.cs.services.Validator;

public class AddFacultyController {
    @FXML TextField FacultyCodeTextField;
    @FXML TextField FacultyNameTextField;

    private FacultyList facultyList;
    private Validator validator = new Validator();

    @FXML
    public void initialize() {
        facultyList = new FacultyList();
    }

    private void clearAllTextFields() {
        FacultyCodeTextField.clear();
        FacultyNameTextField.clear();
    }

    @FXML
    private void onClickConfirm() {
        String code = FacultyCodeTextField.getText().trim();
        String name = FacultyNameTextField.getText().trim();

        try {
            facultyList.addNewFaculty(code, name);

            Modal.close();
            clearAllTextFields();
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
        clearAllTextFields();
    }
}
