package ku.cs.controllers.auth;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class RegisterController {
    @FXML Label FirstNameErrorLabel;
    @FXML Label LastNameErrorLabel;
    @FXML Label StudentIdErrorLabel;
    @FXML Label EmailErrorLabel;
    @FXML Label UsernameErrorLabel;
    @FXML Label PasswordErrorLabel;

    @FXML TextField FirstName;
    @FXML TextField LastName;
    @FXML TextField Id;
    @FXML TextField Email;
    @FXML TextField Username;
    @FXML PasswordField Password;
    @FXML PasswordField PasswordConfirm;

    private UserList userList;
    private Student student;

    @FXML
    public void initialize() {
        userList = new UserList();

        clearErrorLabel();
    }

    private void clearErrorLabel(){
        FirstNameErrorLabel.setText("");
        LastNameErrorLabel.setText("");
        StudentIdErrorLabel.setText("");
        EmailErrorLabel.setText("");
        UsernameErrorLabel.setText("");
        PasswordErrorLabel.setText("");
    }

    private boolean validate(String firstName, String lastName, String studentId, String email, String username, String password, String confirmPassword){
        boolean check = false;

        if(firstName.isEmpty()){
            FirstNameErrorLabel.setText("First name is required");
            check = true;
        }

        if(lastName.isEmpty()){
            LastNameErrorLabel.setText("Last name is required");
            check = true;
        }

        if(studentId.isEmpty()){
            StudentIdErrorLabel.setText("Student ID is required");
            check = true;
        }

        if(email.isEmpty()){
            EmailErrorLabel.setText("Email is required");
            check = true;
        }

        if(username.isEmpty()){
            UsernameErrorLabel.setText("Username is required");
            check = true;
        }

        if(password.isEmpty() || confirmPassword.isEmpty()){
            PasswordErrorLabel.setText("Password is required");
            check = true;
        }else if(!password.equals(confirmPassword)){
            PasswordErrorLabel.setText("Passwords do not match");
            check = true;
        }

        return check;
    }

    @FXML
    private void onClickRegister() throws IOException{
        String firstName = FirstName.getText();
        String lastName = LastName.getText();
        String studentId = Id.getText();
        String email = Email.getText();
        String username = Username.getText().trim().toLowerCase();
        String password = Password.getText();
        String confirmPassword = PasswordConfirm.getText();

        clearErrorLabel();

        if(!validate(firstName, lastName, studentId, email, username, password, confirmPassword)){
            student = (Student)userList.findByStudentId(studentId);

            if(student == null){
                FXAlert.showError("Student not found");
                return;
            }

            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setStudentId(studentId);
            student.setEmail(email);
            student.setUsername(username);
            student.setPassword(password);

            userList.saveAll();

            FXRouter.goTo("login");
        }
    }

    @FXML
    private void onClickBack() throws IOException {
        FXRouter.goTo("login");
    }
}
