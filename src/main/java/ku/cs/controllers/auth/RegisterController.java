package ku.cs.controllers.auth;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import ku.cs.models.users.UserList;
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

    @FXML
    public void initialize() {
        userList = new UserList();
    }

    @FXML
    private void onClickRegister() throws IOException{
        String firstName = FirstName.getText().trim();
        String lastName = LastName.getText().trim();
        String studentId = Id.getText().trim();
        String email = Email.getText().trim().toLowerCase();
        String username = Username.getText().trim().toLowerCase();
        String password = Password.getText().trim();
        String confirmPassword = PasswordConfirm.getText().trim();

        try {
            if (!password.equals(confirmPassword))
                throw new IllegalArgumentException("รหัสผ่านไม่ตรงกัน");

            userList.register(studentId, firstName, lastName, email, username, password);
            FXRouter.goTo("login");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }

    @FXML
    private void onClickBack() throws IOException {
        FXRouter.goTo("login");
    }
}
