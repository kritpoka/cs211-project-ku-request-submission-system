package ku.cs.controllers.admins.faculties;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.services.Modal;

public class AddFacultyController {
    @FXML TextField FacultyCodeTextField;
    @FXML TextField FacultyNameTextField;

    private FacultyList facultyList;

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

        facultyList.addFaculty(new Faculty(code, name));

        Modal.close();
        clearAllTextFields();
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
        clearAllTextFields();
    }
}
