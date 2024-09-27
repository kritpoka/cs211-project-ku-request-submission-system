package ku.cs.controllers.auth;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class RegisterController {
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


        if(!(firstName.isEmpty() || lastName.isEmpty() || studentId.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty())){
            student = (Student)userList.findByStudentId(studentId);

            if(!password.equals(confirmPassword)){
                FXAlert.showWarning("รหัสผ่านไม่ตรงกัน");
                return;
            }

            if(student == null){
                FXAlert.showError("ไม่พบนิสิตในระบบ");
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
        }else{
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
        }
    }

    @FXML
    private void onClickBack() throws IOException {
        FXRouter.goTo("login");
    }
}
