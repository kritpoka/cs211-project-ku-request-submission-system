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

    @FXML private Label FirstnameErrorLabel;
    @FXML private Label LastnameErrorLabel;
    @FXML private Label EmailErrorLabel;
    @FXML private Label StudentIdErrorLabel;

    private UserList userList;
    private StudentList studentList;
    private DepartmentStaff user;
    private Student student;

    @FXML
    public void initialize() {
        userList = new UserList();
        studentList = new StudentList();
        user = (DepartmentStaff) userList.findByUsername(Credential.getUsername());
        clearErrorLabel();
    }

    @FXML
    private void onClickBack() throws Exception{
        Modal.close();
    }

    private boolean validate(String firstname, String lastname, String email, String id){
        boolean check = false;

        if(firstname.isEmpty()){
            FirstnameErrorLabel.setText("First Name is require");
            check = true;
        }

        if(lastname.isEmpty()){
            LastnameErrorLabel.setText("Last Name is require");
            check = true;
        }

        if(email.isEmpty()){
            EmailErrorLabel.setText("Email is require");
            check = true;
        }

        if(id.isEmpty()){
            StudentIdErrorLabel.setText("Student id is require");
            check = true;
        }

        return check;
    }

    private void clearErrorLabel(){
        FirstnameErrorLabel.setText("");
        LastnameErrorLabel.setText("");
        EmailErrorLabel.setText("");
        StudentIdErrorLabel.setText("");
    }

    @FXML
    private void onClickSave() throws Exception{
        String firstName = StudentFirstName.getText();
        String lastName = StudentLastName.getText();
        String email = StudentEmail.getText();
        String id = StudentId.getText();

        clearErrorLabel();

        if(!validate(firstName, lastName, email, id)){
            for(Student obj : studentList.getStudents()){
                if(obj.getStudentId().equals(id)){
                    FXAlert.showWarning("Student with id " + id + " already exists");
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

}
