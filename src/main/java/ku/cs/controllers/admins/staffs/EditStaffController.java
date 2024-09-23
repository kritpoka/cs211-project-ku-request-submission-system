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
import java.util.LinkedHashMap;
import java.util.Map;

public class EditStaffController {

    @FXML Label UsernameLabel;
    @FXML Label FullNameLabel;
    @FXML Label LastLoginLabel;
    @FXML ImageView ProfileImage;

    @FXML TextField FirstNameTextField;
    @FXML TextField LastNameTextField;
    @FXML TextField UsernameTextField;
    @FXML TextField AdvisorCodeTextField;
    @FXML ComboBox<String> RoleListComboBox;
    @FXML ComboBox<String> FacultyListComboBox;
    @FXML ComboBox<String> DepartmentListComboBox;

    private final Map<String, Role> allRoles = new LinkedHashMap<>() {
        {
            put("อาจารย์", Role.ADVISOR);
            put("เจ้าหน้าที่ภาควิชา", Role.DEPARTMENT_STAFF);
            put("เจ้าหน้าที่คณะ", Role.FACULTY_STAFF);
        }
    };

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
        setRoleListComboBoxData();
        setFacultyListComboBoxData();
        setDepartmentListComboBoxData(((Staff)user).getFacultyCode());
        setUserInfo();

        // listeners
        initComboBoxUpdateItemListener();
        initRoleListComboBoxListener();
        initFacultyListComboBoxListener();
    }

    private void setUserInfo() {
        // Labels
        Utils.setImageView(ProfileImage,
                user.getProfileImage(),
                96,
                96,
                10
        );
        UsernameLabel.setText("#" + user.getUsername());
        FullNameLabel.setText(user.getFullName());
        LastLoginLabel.setText(user.getLastLogin());

        // TextFields
        FirstNameTextField.setText(user.getFirstName());
        LastNameTextField.setText(user.getLastName());
        UsernameTextField.setText(user.getUsername());

        RoleListComboBox.getSelectionModel().select(Utils.getRoleLabel(user.getRole()));

        Staff staff = (Staff) user;
        Faculty faculty = facultyList.findFacultyByCode(staff.getFacultyCode());

        switch (user.getRole()) {
            case FACULTY_STAFF:
                DepartmentListComboBox.setDisable(true);
                FacultyListComboBox.getSelectionModel().select(faculty.getName());
                break;

            case ADVISOR, DEPARTMENT_STAFF:
                Department department = departmentList.findDepartmentByCode(staff.getDepartmentCode());

                if (user.isRole(Role.ADVISOR))
                    AdvisorCodeTextField.setText(((Advisor)user).getAdvisorCode());
                else
                    AdvisorCodeTextField.setDisable(true);

                FacultyListComboBox.getSelectionModel().select(faculty.getName());
                DepartmentListComboBox.getSelectionModel().select(department.getName());
                break;
        }
    }

    private void reloadUser() {
        user = (User) userList.findByUsername((String)FXRouter.getData());
    }

    private void setRoleListComboBoxData() {
        for (Map.Entry<String, Role> entry : allRoles.entrySet())
            RoleListComboBox.getItems().add(entry.getKey());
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
        RoleListComboBox.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (item == null || empty) {
                    setText(RoleListComboBox.getPromptText());
                } else {
                    setText(item);
                }
            }
        });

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

    private void initRoleListComboBoxListener() {
        RoleListComboBox.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                if (newValue == null)
                    return;

                DepartmentListComboBox.setDisable(false);
                AdvisorCodeTextField.setDisable(false);

                Role role = allRoles.get(newValue);

                if (role == Role.FACULTY_STAFF || role == Role.DEPARTMENT_STAFF) {
                    AdvisorCodeTextField.clear();
                    AdvisorCodeTextField.setDisable(true);

                    if (role == Role.FACULTY_STAFF) {
                        DepartmentListComboBox.setDisable(true);
                        DepartmentListComboBox.getSelectionModel().clearSelection();
                    }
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

        Role role = allRoles.get(
                RoleListComboBox.getSelectionModel().getSelectedItem()
        );

        String firstName = FirstNameTextField.getText().trim();
        String lastName = LastNameTextField.getText().trim();
        String username = UsernameTextField.getText().trim().toLowerCase();
        String advisorCode = AdvisorCodeTextField.getText().trim();
        String facultyCode = facultyList.findFacultyByName(
                FacultyListComboBox.getSelectionModel().getSelectedItem()
        ).getCode();
        String departmentCode = departmentList.findDepartmentByName(
                DepartmentListComboBox.getSelectionModel().getSelectedItem()
        ).getCode();

        /* if (!user.isRole(role)) {
           switch (role) {
               case FACULTY_STAFF:
                   break;

               case DEPARTMENT_STAFF:
                   break;

               case ADVISOR:
                   break;
           }
        } */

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

        if (role.equals(Role.ADVISOR))
        {
            Advisor advisor = (Advisor) user;

            if (advisor.isAdvisorCode(advisorCode))
                return;

            boolean result = userList.setAdvisorCodeByUsername(advisorCode, user.getUsername());

            if (!result) {
                FXAlert.showWarning("รหัสอาจารย์นี้มีอยู่ในระบบอยู่แล้ว");
                return;
            }
        }
        else if (role.equals(Role.FACULTY_STAFF) || role.equals(Role.DEPARTMENT_STAFF))
        {
            userList.setFacultyCodeByUsername(facultyCode, user.getUsername());
            userList.setDepartmentCodeByUsername(departmentCode, user.getUsername());
        }

        userList.saveAll();
        setUserInfo();
        reloadUser();

        FXRouter.goTo("admin/staff-list");
    }
}
