package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.StudentList;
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
    private StudentList studentList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private DepartmentStaff user;

    @FXML
    public void initialize() {
        userList = new UserList();
        studentList = new StudentList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();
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

        studentList.addNewStudent(new Student(
                null,
                null,
                email,
                firstName,
                lastName,
                null,
                0L,
                true,
                id,
                facultyList.findFacultyByCode("D"),
                departmentList.findDepartmentByCode("D14"),
                null
        ));

        FXRouter.goTo("department/student-list");
    }

}
