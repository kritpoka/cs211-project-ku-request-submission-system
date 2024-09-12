package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;

public class StudentAddController {
    @FXML private TextField StudentFirstName;
    @FXML private TextField StudentLastName;
    @FXML private TextField StudentEmail;
    @FXML private TextField StudentId;

    private UserList userList;
    private DepartmentStaff user;

    @FXML
    public void initialize() {
        userList = new UserList();
        user = (DepartmentStaff) userList.findByUsername(Credential.getUsername());
    }

    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("department/student-list");
    }

    @FXML
    private void onClickSave() throws Exception{
        String firstName = StudentFirstName.getText();
        String lastName = StudentLastName.getText();
        String email = StudentEmail.getText();
        String id = StudentId.getText();

        userList.addNewStudent(email, firstName, lastName, id, user.getFacultyCode(), user.getDepartmentCode());
        userList.saveAll();

        FXRouter.goTo("department/student-list");
    }

}
