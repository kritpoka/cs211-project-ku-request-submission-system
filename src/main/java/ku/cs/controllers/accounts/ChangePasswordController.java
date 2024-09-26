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

        if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            FXAlert.showWarning("การยืนยันรหัสผ่านไม่ถูกต้อง");
            return;
        }

        if (!user.comparePassword(oldPassword)) {
            FXAlert.showError("รหัสผ่านเก่าไม่ถูกต้อง");
            return;
        }

        user.setPassword(newPassword);
        userList.saveAll();

        clearInputTextFiles();
        FXAlert.showInfo("เปลี่ยรหัสผ่านสำเร็จแล้ว");

    }
}
