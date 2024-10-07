package ku.cs.controllers.admins.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.services.Modal;
import ku.cs.services.Validator;
import ku.cs.services.converters.FacultyConverter;

public class AddDepartmentController {
    @FXML TextField DepartmentCodeTextField;
    @FXML TextField DepartmentNameTextField;
    @FXML ComboBox<Faculty> FacultyListComboBox;

    private FacultyList facultyList;
    private DepartmentList departmentList;
    private Validator validator = new Validator();

    @FXML
    public void initialize() {
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        setFacultiesComboBox();
    }

    private void setFacultiesComboBox() {
        FacultyListComboBox.setConverter(new FacultyConverter());

        for (Faculty faculty : facultyList.getFaculties()) {
            FacultyListComboBox.getItems().add(faculty);
        }
    }

    private void clearAllTextFields() {
        DepartmentCodeTextField.clear();
        DepartmentNameTextField.clear();
        FacultyListComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onClickConfirm() {
        String code = DepartmentCodeTextField.getText().trim().toUpperCase();
        String name = DepartmentNameTextField.getText().trim();
        Faculty faculty = FacultyListComboBox.getSelectionModel().getSelectedItem();

        if (code.isEmpty() || name.isEmpty() || faculty == null) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        if (!validator.isAlphaNumber(code)) {
            FXAlert.showWarning("รหัสภาควิชาต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");
            return;
        }

        if (!validator.isThai(name)) {
            FXAlert.showWarning("ชื่อภาควิชาต้องเป็นภาษาไทยเท่านั้น");
            return;
        }

        if (departmentList.findDepartmentByCode(code) != null) {
            FXAlert.showWarning("รหัสภาควิชานี้มีอยู่ในระบบอยู่แล้ว");
            return;
        }

        if (departmentList.findDepartmentByName(name) != null) {
            FXAlert.showWarning("ชื่อภาควิชานี้มีอยู่ในระบบอยู่แล้ว");
            return;
        }

        departmentList.addNewDepartment(new Department(code, name, faculty.getCode()));

        Modal.close();
        clearAllTextFields();
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
        clearAllTextFields();
    }
}
