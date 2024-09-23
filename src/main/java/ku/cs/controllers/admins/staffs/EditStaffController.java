package ku.cs.controllers.admins.staffs;

import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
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
    @FXML ComboBox<String> FacultyListComboBox;
    @FXML ComboBox<String> DepartmentListComboBox;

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
        initComboBoxUpdateItemListener();
        initFacultyListComboBoxListener();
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

        AdvisorCodeTextField.setDisable(true);

        if (user.isRole(Role.ADVISOR))
        {
            AdvisorCodeTextField.setDisable(false);
            AdvisorCodeTextField.setText(((Advisor)user).getAdvisorCode());
        }
        else if (user.isRole(Role.FACULTY_STAFF))
        {
            DepartmentListComboBox.setDisable(true);
            FacultyListComboBox.getSelectionModel().select(faculty.getName());
        }
        else
        {
            Department department = departmentList.findDepartmentByCode(staff.getDepartmentCode());

            FacultyListComboBox.getSelectionModel().select(faculty.getName());
            DepartmentListComboBox.getSelectionModel().select(department.getName());
        }
    }

    private void reloadUser() {
        user = (User) userList.findByUsername((String)FXRouter.getData());
    }

    private void setFacultyListComboBoxData() {
        for (Faculty faculty : facultyList.getFaculties())
            FacultyListComboBox.getItems().add(faculty.getName());
    }

    private void setDepartmentListComboBoxData(String facultyCode) {
        if (facultyCode == null)
            return;

        DepartmentListComboBox.getItems().clear();

        for (Department department : departmentList.getDepartments(facultyCode))
            DepartmentListComboBox.getItems().add(department.getName());
    }

    private void initComboBoxUpdateItemListener() {
        FacultyListComboBox.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (item == null || empty) {
                    setText(FacultyListComboBox.getPromptText());
                } else {
                    setText(item);
                }
            }
        });

        DepartmentListComboBox.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (item == null || empty) {
                    setText(DepartmentListComboBox.getPromptText());
                } else {
                    setText(item);
                }
            }
        });
    }

    private void initFacultyListComboBoxListener() {
        FacultyListComboBox.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                Faculty faculty = facultyList.findFacultyByName(newValue);

                if (faculty == null)
                    return;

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

        String firstName = FirstNameTextField.getText().trim();
        String lastName = LastNameTextField.getText().trim();
        String username = UsernameTextField.getText().trim().toLowerCase();
        String advisorCode = AdvisorCodeTextField.getText().trim();
        String facultyCode = facultyList.findFacultyByName(
                    FacultyListComboBox
                            .getSelectionModel()
                            .getSelectedItem()
                ).getCode();
        String departmentCode = departmentList.findDepartmentByName(
                    DepartmentListComboBox
                        .getSelectionModel()
                        .getSelectedItem()
                ).getCode();

        if (!user.isFullName(firstName + " " + lastName)) {
            boolean result = userList.setFullNameByUsername(
                    firstName,
                    lastName,
                    user.getUsername()
            );

            if (!result) {
                FXAlert.showWarning("ชื่อจริงหรือนามสกุลนี้มีอยู่ในระบบอยู่แล้ว");
                return;
            }
        }

        if (!user.isUsername(username)) {
           boolean result = userList.setUsernameByOldUsername(username, user.getUsername());

           if (!result) {
               FXAlert.showWarning("บัญชีผู้ใช้งานนี้มีอยู่ในระบบอยู่แล้ว");
               return;
           }
        }

        if (user.isRole(Role.ADVISOR)) {
            Advisor advisor = (Advisor) user;

            if (advisor.isAdvisorCode(advisorCode)) {
                boolean result = userList.setAdvisorCodeByUsername(advisorCode, user.getUsername());

                if (!result) {
                    FXAlert.showWarning("รหัสอาจารย์นี้มีอยู่ในระบบอยู่แล้ว");
                    return;
                }
            }
        }

        userList.setFacultyCodeByUsername(facultyCode, user.getUsername());
        userList.setDepartmentCodeByUsername(departmentCode, user.getUsername());
        userList.saveAll();

        setUserInfo();
        reloadUser();

        FXRouter.goTo("admin/staff-list");
    }
}
