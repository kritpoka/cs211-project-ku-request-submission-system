package ku.cs.controllers.auth;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.User;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;

import java.io.IOException;

public class SetupNewPasswordController {
    @FXML private PasswordField PasswordTextField;
    @FXML private PasswordField ConfirmPasswordTextField;

    UserList userList;
    User user;

    @FXML
    public void initialize() {
        userList = new UserList();
        user = (User) userList.findByUsername(Credential.getUsername());
    }

    @FXML
    private  void onClickContinue() throws IOException {
        String newPassword = PasswordTextField.getText().trim();
        String confirmPassword = ConfirmPasswordTextField.getText().trim();

        try {
            if (!newPassword.equals(confirmPassword))
                throw new IllegalArgumentException("การยืนยันรหัสผ่านไม่ถูกต้อง");

            userList.setupPassword(
                    newPassword,
                    user.getUsername()
            );

            Utils.goToMainPageOfRole(user.getRole());
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }

    @FXML
    private void onClickBack() throws IOException {
        FXRouter.goTo("login");
    }
}
