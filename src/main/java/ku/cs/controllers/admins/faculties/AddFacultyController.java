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

        if (code.isEmpty() || name.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        if (!validator.isAlphaNumber(code)) {
            FXAlert.showWarning("รหัสคณะต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");
            return;
        }

        if (!validator.isThai(name)) {
            FXAlert.showWarning("ชื่อคณะต้องเป็นภาษาไทยเท่านั้น");
            return;
        }

        if (facultyList.findByCode(code) != null) {
            FXAlert.showWarning("รหัสคณะนี้มีอยู่ในระบบอยู่แล้ว");
            return;
        }

        if (facultyList.findByName(name) != null) {
            FXAlert.showWarning("ชื่อคณะนี้มีอยู่ในระบบอยู่แล้ว");
            return;
        }

        facultyList.addNewFaculty(
                FacultyCodeTextField.getText().trim(),
                FacultyNameTextField.getText().trim()
        );

        Modal.close();
        clearAllTextFields();
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
        clearAllTextFields();
    }
}
