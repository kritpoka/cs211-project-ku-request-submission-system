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
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.models.users.roles.FacultyStaff;
import ku.cs.models.users.types.Role;
import ku.cs.services.Modal;
import ku.cs.services.Utils;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class AddStaffController {
    @FXML ComboBox<String> RoleListComboBox;
    @FXML TextField FirstNameTextField;
    @FXML TextField LastNameTextField;
    @FXML TextField UsernameTextField;
    @FXML PasswordField PasswordTextField;
    @FXML TextField AdvisorCodeTextField;
    @FXML ComboBox<String> FacultyListComboBox;
    @FXML ComboBox<String> DepartmentListComboBox;

    private AdvisorList advisorList;
    private DepartmentStaffList departmentStaffList;
    private FacultyStaffList facultyStaffList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    HashMap<String, Role> roles = new LinkedHashMap<>() {
        {
            put(Utils.getRoleLabel(Role.ADVISOR), Role.ADVISOR);
            put(Utils.getRoleLabel(Role.DEPARTMENT_STAFF), Role.DEPARTMENT_STAFF);
            put(Utils.getRoleLabel(Role.FACULTY_STAFF), Role.FACULTY_STAFF);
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
        onDepartmentListComboBoxChanged();
    }

    private void setRoleListComboBox() {
       RoleListComboBox.getItems().addAll(roles.keySet());
       RoleListComboBox.getSelectionModel().selectFirst();
    }

    private void setFacultyListComboBox() {
        for (Faculty faculty : facultyList.getFaculties())
            FacultyListComboBox.getItems().add(faculty.getName());
    }

    private void setDepartmentListComboBoxByFacultyCode(String facultyCode) {
        DepartmentListComboBox.getItems().clear();

        for (Department department : departmentList.getDepartments(facultyCode))
            DepartmentListComboBox.getItems().add(department.getName());
    }

    private void onRoleListComboBoxChanged() {
        RoleListComboBox.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                Role role = roles.get(newValue);

                AdvisorCodeTextField.clear();
                AdvisorCodeTextField.setDisable(true);
                DepartmentListComboBox.setDisable(true);

                if (role == Role.ADVISOR) {
                    AdvisorCodeTextField.setDisable(false);
                    DepartmentListComboBox.setDisable(false);
                } else if (role == Role.FACULTY_STAFF)
                    DepartmentListComboBox.getSelectionModel().clearSelection();
                else
                    DepartmentListComboBox.setDisable(false);
            }
        });
    }

    private void onFacultyListComboBoxChanged() {
        FacultyListComboBox.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                Faculty faculty = facultyList.findFacultyByName(newValue);

                setDepartmentListComboBoxByFacultyCode(faculty.getCode());
            }
        });
    }

    private void onDepartmentListComboBoxChanged() {
        Utils.onPromptTextListener(DepartmentListComboBox);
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
        FacultyListComboBox.getSelectionModel().clearSelection();
        DepartmentListComboBox.getSelectionModel().clearSelection();
    }

    @FXML
    private void onClickConfirm() {
        String firstName = FirstNameTextField.getText().trim();
        String lastName = LastNameTextField.getText().trim();
        String username = UsernameTextField.getText().trim().toLowerCase();
        String password = PasswordTextField.getText().trim();
        String advisorCode = AdvisorCodeTextField.getText().trim();
        String facultyCode = facultyList.findFacultyByName(
                FacultyListComboBox.getSelectionModel().getSelectedItem()
        ).getCode();

        Role role = roles.get(RoleListComboBox.getSelectionModel().getSelectedItem());

        if (role == Role.FACULTY_STAFF)
        {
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
                            facultyCode
                    )
            );
            facultyStaffList.save();
        }
        else {
            String departmentCode = departmentList.findDepartmentByName(
                    DepartmentListComboBox.getSelectionModel().getSelectedItem()
            ).getCode();

            if (role == Role.ADVISOR) {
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
                                facultyCode,
                                departmentCode
                        )
                );
                advisorList.save();
            } else {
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
                                facultyCode,
                                departmentCode
                        )
                );
                departmentStaffList.save();
            }
        }

        clearAllTextFields();
        Modal.close();
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
    }
}
