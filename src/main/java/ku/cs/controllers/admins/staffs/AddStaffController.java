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
import ku.cs.services.filters.faculties.FilterDepartmentByFaculty;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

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

                List<Department> departments = departmentList.getDepartments(
                        new FilterDepartmentByFaculty(faculty)
                );

                for (Department department : departments)
                    DepartmentListComboBox.getItems().add(department);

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

        try {
            switch (userRole) {
                case FACULTY_STAFF:
                    facultyStaffList.addNewFacultyStaff(
                            username,
                            password,
                            firstName,
                            lastName,
                            faculty
                    );
                    break;

                case DEPARTMENT_STAFF:
                    departmentStaffList.addNewDepartmentStaff(
                            username,
                            password,
                            firstName,
                            lastName,
                            faculty,
                            department
                    );
                    break;

                case ADVISOR:
                    advisorList.addNewAdvisor(
                                    username,
                                    password,
                                    firstName,
                                    lastName,
                                    advisorCode,
                                    faculty,
                                    department
                    );
            }

            clearAllTextFields();
            Modal.close();
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
    }
}
