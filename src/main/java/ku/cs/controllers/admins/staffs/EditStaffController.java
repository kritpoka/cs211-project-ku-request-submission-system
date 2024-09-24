package ku.cs.controllers.admins.staffs;

import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.*;
import ku.cs.models.users.types.Role;
import ku.cs.models.users.types.Staff;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.converters.DepartmentConverter;
import ku.cs.services.converters.FacultyConverter;

import java.io.IOException;

public class EditStaffController {

    @FXML Label UsernameLabel;
    @FXML Label FullNameLabel;
    @FXML Label RoleLabel;
    @FXML Label LastLoginLabel;
    @FXML ImageView ProfileImage;

    @FXML TextField FirstNameTextField;
    @FXML TextField LastNameTextField;
    @FXML TextField UsernameTextField;
    @FXML TextField AdvisorCodeTextField;
    @FXML ComboBox<Faculty> FacultyListComboBox;
    @FXML ComboBox<Department> DepartmentListComboBox;

    private UserList userList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private User user;

    @FXML
    public void initialize() {
        userList = new UserList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        user = (User) userList.findByUsername((String)FXRouter.getData());

        // inits
        setFacultyListComboBoxData();
        setDepartmentListComboBoxData(((Staff)user).getFacultyCode());
        setUserInfo();

        // listeners
        onFacultyListComboBoxChanged();
    }

    private void setUserInfo() {
        // Labels
        Utils.setImageView(ProfileImage,
                user.getProfileImage(),
                128,
                128,
                10
        );
        UsernameLabel.setText("#" + user.getUsername());
        FullNameLabel.setText(user.getFullName());
        RoleLabel.setText(user.getRoleLabel());
        LastLoginLabel.setText(user.getLastLogin() == 0 ? "ยังไม่มีการเข้าสู่ระบบ" : Utils.getDateTimeFormatter(user.getLastLogin()));

        // TextFields
        FirstNameTextField.setText(user.getFirstName());
        LastNameTextField.setText(user.getLastName());
        UsernameTextField.setText(user.getUsername());

        Staff staff = (Staff) user;
        Faculty faculty = facultyList.findFacultyByCode(staff.getFacultyCode());
        Department department = departmentList.findDepartmentByCode(staff.getDepartmentCode());

        AdvisorCodeTextField.setDisable(true);

        if (user.isRole(Role.FACULTY_STAFF))
        {
            DepartmentListComboBox.setDisable(true);
            FacultyListComboBox.getSelectionModel().select(faculty);
        }
        else
        {

            if (user.isRole(Role.ADVISOR)) {
                AdvisorCodeTextField.setDisable(false);
                AdvisorCodeTextField.setText(((Advisor)user).getAdvisorCode());
            }

            FacultyListComboBox.getSelectionModel().select(faculty);
            DepartmentListComboBox.getSelectionModel().select(department);
        }
    }

    private void reloadUser() {
        user = (User) userList.findByUsername((String)FXRouter.getData());
    }

    private void setFacultyListComboBoxData() {
        FacultyListComboBox.getItems().clear();
        FacultyListComboBox.setConverter(new FacultyConverter());

        for (Faculty faculty : facultyList.getFaculties()) {
            FacultyListComboBox.getItems().add(faculty);
        }
    }

    private void setDepartmentListComboBoxData(String facultyCode) {
        DepartmentListComboBox.getItems().clear();
        DepartmentListComboBox.setConverter(new DepartmentConverter());

        for (Department department : departmentList.getDepartments(facultyCode)) {
            DepartmentListComboBox.getItems().add(department);
        }
    }

    private void onFacultyListComboBoxChanged() {
        FacultyListComboBox.valueProperty().addListener(new ChangeListener<Faculty>() {
            @Override
            public void changed(ObservableValue<? extends Faculty> observableValue, Faculty t, Faculty faculty) {
                setDepartmentListComboBoxData(faculty.getCode());
            }
        });
    }

    @FXML
    private void onClickCancel() throws IOException {
        FXRouter.goTo("admin/staff-list");
    }

    @FXML
    private void onClickConfirm() throws IOException {
        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if (!isConfirm)
            return;

        // inputs
        String firstName = FirstNameTextField.getText().trim();
        String lastName = LastNameTextField.getText().trim();
        String fullName = firstName + " " + lastName;
        String username = UsernameTextField.getText().trim().toLowerCase();
        String advisorCode = AdvisorCodeTextField.getText().trim();
        Faculty faculty = FacultyListComboBox.getSelectionModel().getSelectedItem();
        Department department = DepartmentListComboBox.getSelectionModel().getSelectedItem();

        // validators
        if (firstName.isEmpty() || lastName.isEmpty() || fullName.equals(" ") || username.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        if (faculty == null) {
            FXAlert.showWarning("กรุณาเลือกคณะที่ต้องการให้สังกัด");
            return;
        }

        if (!user.isRole(Role.FACULTY_STAFF) && department == null) {
            FXAlert.showWarning("กรุณาเลือกภาควิชาที่ต้องการให้สังกัด");
            return;
        }

        // running code
        if (!user.isFullName(fullName)) {
            userList.setUserFullNameByUsername(
                    firstName,
                    lastName,
                    user.getUsername()
            );
        }

        if (!user.isUsername(username)) {
           boolean result = userList.setUserUsernameByUsername(username, user.getUsername());

           if (!result) {
               FXAlert.showWarning("บัญชีผู้ใช้งานนี้มีอยู่ในระบบอยู่แล้ว");
               return;
           }
        }

        if (user.isRole(Role.ADVISOR)) {
            if (advisorCode.isEmpty()) {
                FXAlert.showWarning("กรุณากรอกรหัสอาจารย์");
                return;
            }

            Advisor advisor = (Advisor) user;

            if (!advisor.isAdvisorCode(advisorCode)) {
                boolean result = userList.setUserAdvisorCodeByUsername(advisorCode, user.getUsername());

                if (!result) {
                    FXAlert.showWarning("รหัสอาจารย์นี้มีอยู่ในระบบอยู่แล้ว");
                    return;
                }
            }
        }

        userList.setUserFacultyCodeByUsername(faculty.getCode(), user.getUsername());
        userList.setUserDepartmentCodeByUsername(department.getCode(), user.getUsername());
        userList.saveAll();

        setUserInfo();
        reloadUser();

        FXRouter.goTo("admin/staff-list");
    }
}
