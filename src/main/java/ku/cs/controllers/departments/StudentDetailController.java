package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.StudentList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;


public class StudentDetailController {
    @FXML TextField StudentFirstName;
    @FXML  TextField StudentLastName;
    @FXML  TextField StudentEmail;
    @FXML  TextField StudentId;

    @FXML Label FirstNameErrorLabel;
    @FXML Label LastNameErrorLabel;
    @FXML Label EmailErrorLabel;
    @FXML Label StudentIdErrorLabel;

    private UserList userList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private Student student;

    @FXML
    public void initialize(){
        userList = new UserList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        String studentEmail = (String) FXRouter.getData();
        student = (Student)userList.findByEmail(studentEmail);

        showStudent(student);

        clearErrorLabel();
    }

    private void clearErrorLabel(){
        FirstNameErrorLabel.setText("");
        LastNameErrorLabel.setText("");
        EmailErrorLabel.setText("");
        StudentIdErrorLabel.setText("");
    }

    private boolean validate(String firstName, String lastName, String email, String id){
        boolean check = false;

        if(firstName.isEmpty()){
            FirstNameErrorLabel.setText("First name is empty");
            check = true;
        }

        if(lastName.isEmpty()){
            LastNameErrorLabel.setText("Last name is empty");
            check = true;
        }

        if(email.isEmpty()){
            EmailErrorLabel.setText("Email is empty");
            check = true;
        }

        if(id.isEmpty()){
            StudentIdErrorLabel.setText("Student id is empty");
            check = true;
        }

        return check;
    }

    private void showStudent(Student student) {
        StudentFirstName.setText(student.getFirstName());
        StudentLastName.setText(student.getLastName());
        StudentEmail.setText(student.getEmail());
        StudentId.setText(student.getStudentId());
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

        clearErrorLabel();

        if(!validate(firstName, lastName, email, id)){
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);
            student.setStudentId(id);
            student.setFaculty(facultyList.findFacultyByCode("D"));
            student.setDepartment(departmentList.findDepartmentByCode("D14"));

            userList.saveAll();

            FXRouter.goTo("department/student-list");
        }
    }
}
