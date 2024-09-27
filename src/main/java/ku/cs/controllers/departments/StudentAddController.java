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
        String id = StudentId.getText();

        if(firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || id.isEmpty()){
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        for(Student obj : studentList.getStudents()){
            if(obj.getStudentId().equals(id)){
                FXAlert.showWarning("รหัสนิสิต " + id + " มีอยู่ในระบบแล้ว");
                return;
            }
        }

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
                user.getFaculty(),
                user.getDepartment(),
                null
        ));

        Modal.close();
    }

}
