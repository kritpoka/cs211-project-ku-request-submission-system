package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.converters.AdvisorNameConverter;
import ku.cs.services.filters.users.FilterUserByDepartment;
import ku.cs.services.filters.users.FilterUserByRole;

import java.util.List;

public class StudentDetailController {
    @FXML private ImageView ProfileImageView;
    @FXML private Label StudentIDLabel;
    @FXML private Label StudentNameLabel;
    @FXML private Label LastLoginLabel;

    @FXML TextField StudentFirstName;
    @FXML TextField StudentLastName;
    @FXML TextField StudentUsername;
    @FXML TextField StudentEmail;
    @FXML TextField StudentId;
    @FXML ComboBox<Advisor> AdvisorComboBox;


    private UserList userList;
    private Student student;
    private AdvisorList advisorList;

    @FXML
    public void initialize(){
        userList = new UserList();
        advisorList = new AdvisorList();

        String studentId = (String) FXRouter.getData();
        student = (Student)userList.findByStudentId(studentId);

        setStudentData();
        setAdvisorComboBox();
    }

    private void setStudentData() {
        Utils.setImageView(ProfileImageView,
                student.getProfileImage(),
                128,
                128,
                10
        );
        StudentIDLabel.setText("#" + student.getStudentId());
        StudentNameLabel.setText(student.getFullName());
        LastLoginLabel.setText(Utils.getDateTimeFormatter(student.getLastLogin()));

        StudentFirstName.setText(student.getFirstName());
        StudentLastName.setText(student.getLastName());
        StudentUsername.setText(student.getUsername());
        StudentEmail.setText(student.getEmail());
        StudentId.setText(student.getStudentId());
    }

    private void setAdvisorComboBox(){
        AdvisorComboBox.getItems().clear();
        AdvisorComboBox.getItems().add(null);

        List<Object> advisors = userList.getUsers(
                new FilterUserByRole(UserRole.ADVISOR),
                new FilterUserByDepartment(student.getDepartment())
        );

        for(Object obj : advisors){
            AdvisorComboBox.getItems().add((Advisor) obj);
        }

        AdvisorComboBox.setConverter(new AdvisorNameConverter());
        AdvisorComboBox.getSelectionModel().select(student.getAdvisor());
    }

    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("department/student-list");
    }

    @FXML
    private void onClickSave() throws Exception{
        String firstName = StudentFirstName.getText();
        String lastName = StudentLastName.getText();
        String email = StudentEmail.getText().toLowerCase();
        String id = StudentId.getText();
        Advisor advisor = AdvisorComboBox.getSelectionModel().getSelectedItem();

        try {
            userList.updateStudentByStudentId(
                    firstName,
                    lastName,
                    email,
                    id,
                    advisor,
                    student.getStudentId()
            );

            FXRouter.goTo("department/student-list");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }
}
