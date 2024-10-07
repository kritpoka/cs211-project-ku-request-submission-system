package ku.cs.controllers.admins.staffs;

import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.DepartmentStaffList;
import ku.cs.models.users.FacultyStaffList;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.models.users.roles.FacultyStaff;
import ku.cs.models.users.enums.UserRole;
import ku.cs.services.Modal;
import ku.cs.services.Utils;
import ku.cs.services.Validator;
import ku.cs.services.converters.DepartmentConverter;
import ku.cs.services.converters.FacultyConverter;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class AddStaffController {
    @FXML ComboBox<String> RoleListComboBox;
    @FXML TextField FirstNameTextField;
    @FXML TextField LastNameTextField;
    @FXML TextField UsernameTextField;
    @FXML PasswordField PasswordTextField;
    @FXML TextField AdvisorCodeTextField;
    @FXML ComboBox<Faculty> FacultyListComboBox;
    @FXML ComboBox<Department> DepartmentListComboBox;

    private AdvisorList advisorList;
    private DepartmentStaffList departmentStaffList;
    private FacultyStaffList facultyStaffList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private Validator validator = new Validator();

    HashMap<String, UserRole> roles = new LinkedHashMap<>() {
        {
            put(Utils.getRoleLabel(UserRole.ADVISOR), UserRole.ADVISOR);
            put(Utils.getRoleLabel(UserRole.DEPARTMENT_STAFF), UserRole.DEPARTMENT_STAFF);
            put(Utils.getRoleLabel(UserRole.FACULTY_STAFF), UserRole.FACULTY_STAFF);
        }
    };

    @FXML
    public void initialize() {
        advisorList = new AdvisorList();
        departmentStaffList = new DepartmentStaffList();
        facultyStaffList = new FacultyStaffList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        // inits
        setRoleListComboBox();
        setFacultyListComboBox();

        // listeners
        onRoleListComboBoxChanged();
        onFacultyListComboBoxChanged();
    }

    private void setRoleListComboBox() {
       RoleListComboBox.getItems().addAll(roles.keySet());
       RoleListComboBox.getSelectionModel().selectFirst();
    }

    private void setFacultyListComboBox() {
        FacultyListComboBox.setConverter(new FacultyConverter());

        for (Faculty faculty : facultyList.getFaculties())
            FacultyListComboBox.getItems().add(faculty);
    }

    private void onRoleListComboBoxChanged() {
        RoleListComboBox.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                UserRole userRole = roles.get(newValue);

                AdvisorCodeTextField.clear();
                AdvisorCodeTextField.setDisable(true);
                DepartmentListComboBox.setDisable(true);

                if (userRole == UserRole.ADVISOR) {
                    AdvisorCodeTextField.setDisable(false);
                    DepartmentListComboBox.setDisable(false);
                } else if (userRole == UserRole.FACULTY_STAFF)
                    DepartmentListComboBox.getSelectionModel().selectFirst();
                else
                    DepartmentListComboBox.setDisable(false);
            }
        });
    }

    private void onFacultyListComboBoxChanged() {
        FacultyListComboBox.valueProperty().addListener(new ChangeListener<Faculty>() {
            @Override
            public void changed(ObservableValue<? extends Faculty> observable, Faculty t, Faculty faculty) {
                DepartmentListComboBox.getItems().clear();
                DepartmentListComboBox.setConverter(new DepartmentConverter());

                for (Department department : departmentList.getDepartments()) {
                    if (department.isFacultyCode(faculty.getCode()))
                        DepartmentListComboBox.getItems().add(department);
                }

                DepartmentListComboBox.getSelectionModel().selectFirst();
            }
        });
    }

    @FXML
    private void onClickGeneratePassword() {
        String password = Utils.generatePassword(16);

        PasswordTextField.setText(password);

        // copy to clipboard
        Clipboard clipboard = Clipboard.getSystemClipboard();
        ClipboardContent content = new ClipboardContent();

        content.putString(password);
        clipboard.setContent(content);

        FXAlert.showInfo("กำหนดรหัสผ่านสำเร็จ", "รหัสผ่าน : " + password);
    }

    private void clearAllTextFields() {
        RoleListComboBox.getSelectionModel().selectFirst();
        FirstNameTextField.clear();
        LastNameTextField.clear();
        UsernameTextField.clear();
        PasswordTextField.clear();
        AdvisorCodeTextField.clear();
        FacultyListComboBox.getSelectionModel().selectFirst();
        DepartmentListComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onClickConfirm() {
        // inputs
        UserRole userRole = roles.get(RoleListComboBox.getSelectionModel().getSelectedItem());
        String firstName = FirstNameTextField.getText().trim();
        String lastName = LastNameTextField.getText().trim();
        String username = UsernameTextField.getText().trim().toLowerCase();
        String password = PasswordTextField.getText().trim();
        String advisorCode = AdvisorCodeTextField.getText().trim();
        Faculty faculty = FacultyListComboBox.getSelectionModel().getSelectedItem();
        Department department = DepartmentListComboBox.getSelectionModel().getSelectedItem();

        // validators
        if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || password.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        if (!validator.isThai(firstName) || !validator.isThai(lastName)) {
            FXAlert.showWarning("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");
            return;
        }

        if (!validator.min(username, 6)) {
            FXAlert.showWarning("ชื่อบัญชีผู้ใช้ต้องมีอย่างน้อย 6 ตัวอักษร");
            return;
        }

        if (!validator.isAlphaNumber(username)) {
            FXAlert.showWarning("ชื่อบัญชีผู้ใช้ต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");
            return;
        }

        if (!validator.isAlphaNumber(advisorCode)) {
            FXAlert.showWarning("รหัสอาจารย์ต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");
            return;
        }

        if (faculty == null) {
            FXAlert.showWarning("กรุณาเลือกคณะที่ต้องการให้สังกัด");
            return;
        }

        if (!userRole.equals(UserRole.FACULTY_STAFF) && department == null) {
            FXAlert.showWarning("กรุณาเลือกภาควิชาที่ต้องการให้สังกัด");
            return;
        }

        switch (userRole) {
            case FACULTY_STAFF:
                facultyStaffList.addNewFacultyStaff(
                        new FacultyStaff(
                                username,
                                Utils.hashPassword(password),
                                null,
                                firstName,
                                lastName,
                                null,
                                0L,
                                true,
                                faculty
                        )
                );

                facultyStaffList.save();
                break;

            case DEPARTMENT_STAFF:
                departmentStaffList.addNewDepartmentStaff(
                        new DepartmentStaff(
                                username,
                                Utils.hashPassword(password),
                                null,
                                firstName,
                                lastName,
                                null,
                                0L,
                                true,
                                faculty,
                                department
                        )
                );

                departmentStaffList.save();
                break;

            case ADVISOR:
                if (advisorCode.isEmpty()) {
                    FXAlert.showWarning("กรุณากรอกรหัสอาจารย์");
                    return;
                }

                advisorList.addNewAdvisor(
                        new Advisor(
                                username,
                                Utils.hashPassword(password),
                                null,
                                firstName,
                                lastName,
                                null,
                                0L,
                                true,
                                advisorCode,
                                faculty,
                                department
                        )
                );

                advisorList.save();
        }

        clearAllTextFields();
        Modal.close();
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
    }
}
