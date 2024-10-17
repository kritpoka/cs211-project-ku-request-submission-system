package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.StudentList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Modal;
import ku.cs.services.converters.AdvisorNameConverter;
import ku.cs.services.filters.users.FilterUserByDepartment;
import ku.cs.services.filters.users.FilterUserByRole;

import java.util.List;
import java.util.Objects;

public class StudentAddController {
    @FXML private TextField StudentFirstName;
    @FXML private TextField StudentLastName;
    @FXML private TextField StudentEmail;
    @FXML private TextField StudentId;
    @FXML private ComboBox<Advisor> AdvisorComboBox;

    private UserList userList;
    private StudentList studentList;
    private DepartmentStaff user;
    private Student student;

    @FXML
    public void initialize() {
        userList = new UserList();
        studentList = new StudentList();
        user = (DepartmentStaff) userList.findByUsername(Credential.getUsername());

        setAdvisorComboBox();
    }

    @FXML
    private void onClickBack() throws Exception{
        Modal.close();
    }

    @FXML
    private void setAdvisorComboBox(){
        AdvisorComboBox.getItems().clear();
        AdvisorComboBox.getItems().add(null);

        List<Object> advisors = userList.getUsers(
                new FilterUserByRole(UserRole.ADVISOR),
                new FilterUserByDepartment(user.getDepartment()
        ));

        for(Object advisor : advisors){
            AdvisorComboBox.getItems().add((Advisor) advisor);
        }

        AdvisorComboBox.setConverter(new AdvisorNameConverter());
        AdvisorComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onClickSave() throws Exception{
        String firstName = StudentFirstName.getText();
        String lastName = StudentLastName.getText();
        String email = StudentEmail.getText().toLowerCase();
        String studentId = StudentId.getText();
        Advisor advisor = AdvisorComboBox.getSelectionModel().getSelectedItem();

        try {
            studentList.addNewStudent(
                    email,
                    firstName,
                    lastName,
                    studentId,
                    user.getFaculty(),
                    user.getDepartment(),
                    advisor
            );
            Modal.close();
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }
}
