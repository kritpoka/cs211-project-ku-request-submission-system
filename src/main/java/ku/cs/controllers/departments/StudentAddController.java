package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ku.cs.models.users.StudentList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Modal;

public class StudentAddController {
    @FXML private TextField StudentFirstName;
    @FXML private TextField StudentLastName;
    @FXML private TextField StudentEmail;
    @FXML private TextField StudentId;

    private UserList userList;
    private StudentList studentList;
    private DepartmentStaff user;
    private Student student;

    @FXML
    public void initialize() {
        userList = new UserList();
        studentList = new StudentList();
        user = (DepartmentStaff) userList.findByUsername(Credential.getUsername());
    }

    @FXML
    private void onClickBack() throws Exception{
        Modal.close();
    }

    @FXML
    private void onClickSave() throws Exception{
        String firstName = StudentFirstName.getText();
        String lastName = StudentLastName.getText();
        String email = StudentEmail.getText();
        String studentId = StudentId.getText();

        try {
            studentList.addNewStudent(
                    email,
                    firstName,
                    lastName,
                    studentId,
                    user.getFaculty(),
                    user.getDepartment()
            );
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }

        Modal.close();
    }

}
