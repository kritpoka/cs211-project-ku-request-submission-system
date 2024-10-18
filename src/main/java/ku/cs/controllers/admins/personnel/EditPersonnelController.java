package ku.cs.controllers.admins.personnel;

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
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.*;
import ku.cs.models.users.enums.UserRole;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.converters.DepartmentConverter;
import ku.cs.services.converters.FacultyConverter;
import ku.cs.services.filters.faculties.FilterDepartmentByFaculty;

import java.io.IOException;
import java.util.List;

public class EditPersonnelController {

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
        setDepartmentListComboBoxData(((Personnel)user).getFaculty());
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

        Personnel personnel = (Personnel) user;

        if (user.isRole(UserRole.FACULTY_STAFF))
        {
            DepartmentListComboBox.setDisable(true);
            FacultyListComboBox.getSelectionModel().select(personnel.getFaculty());
        }
        else
        {

            if (user.isRole(UserRole.ADVISOR)) {
                AdvisorCodeTextField.setDisable(false);
                AdvisorCodeTextField.setText(((Advisor)user).getAdvisorCode());
            }

            FacultyListComboBox.getSelectionModel().select(personnel.getFaculty());
            DepartmentListComboBox.getSelectionModel().select(personnel.getDepartment());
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

    private void setDepartmentListComboBoxData(Faculty faculty) {
        DepartmentListComboBox.getItems().clear();
        DepartmentListComboBox.setConverter(new DepartmentConverter());

        List<Department> departments = departmentList.getDepartments(
            new FilterDepartmentByFaculty(faculty)
        );

        for (Department department : departments)
                DepartmentListComboBox.getItems().add(department);

        DepartmentListComboBox.getSelectionModel().selectFirst();
    }

    private void onFacultyListComboBoxChanged() {
        FacultyListComboBox.valueProperty().addListener(new ChangeListener<Faculty>() {
            @Override
            public void changed(ObservableValue<? extends Faculty> observableValue, Faculty t, Faculty faculty) {
                setDepartmentListComboBoxData(faculty);
            }
        });
    }

    @FXML
    private void onClickCancel() throws IOException {
        FXRouter.goTo("admin/personnel-list");
    }

    @FXML
    private void onClickConfirm() throws IOException {
        if (!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try {
            userList.updatePersonnelByUsername(
                    FirstNameTextField.getText().trim(),
                    LastNameTextField.getText().trim(),
                    UsernameTextField.getText().trim().toLowerCase(),
                    AdvisorCodeTextField.getText().trim(),
                    FacultyListComboBox.getSelectionModel().getSelectedItem(),
                    DepartmentListComboBox.getSelectionModel().getSelectedItem(),
                    user.getRole(),
                    user.getUsername()
            );

            setUserInfo();
            reloadUser();

            FXRouter.goTo("admin/personnel-list");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }
}
