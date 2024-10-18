package ku.cs.controllers.accounts;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.User;
import ku.cs.services.Credential;
import ku.cs.services.Utils;

public class ChangePasswordController {
    @FXML TextField OldPasswordTextField;
    @FXML TextField NewPasswordTextField;
    @FXML TextField ConfirmPasswordTextField;

    private UserList userList;
    private User user;

    @FXML
    private void initialize() {
        userList = new UserList();
        user = (User) userList.findByUsername(Credential.getUsername());
    }

    private void clearInputTextFiles() {
        OldPasswordTextField.clear();
        NewPasswordTextField.clear();
        ConfirmPasswordTextField.clear();
    }

    @FXML
    private void onClickConfirm() {
        String oldPassword = OldPasswordTextField.getText().trim();
        String newPassword = NewPasswordTextField.getText().trim();
        String confirmPassword = ConfirmPasswordTextField.getText().trim();

        try {
            if (!newPassword.equals(confirmPassword))
                throw new IllegalArgumentException("การยืนยันรหัสผ่านไม่ถูกต้อง");

            userList.changePassword(oldPassword, newPassword, user.getUsername());

            clearInputTextFiles();
            FXAlert.showInfo("เปลี่ยรหัสผ่านสำเร็จแล้ว");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }
}
