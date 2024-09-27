package ku.cs.controllers.admins.faculties;

import com.dustinredmond.fxalert.FXAlert;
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

        if (code.isEmpty() || name.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        boolean isFacultyCodeExist = facultyList.findFacultyByCode(code) != null;

        if (isFacultyCodeExist) {
            FXAlert.showWarning("รหัสคณะนี้มีอยู่ในระบบอยู่แล้ว");
            return;
        }

        boolean isFacultyNameExist = facultyList.findFacultyByName(name) != null;

        if (isFacultyNameExist) {
            FXAlert.showWarning("ชื่อคณะนี้มีอยู่ในระบบอยู่แล้ว");
            return;
        }

        facultyList.addNewFaculty(new Faculty(code, name));

        Modal.close();
        clearAllTextFields();
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
        clearAllTextFields();
    }
}
