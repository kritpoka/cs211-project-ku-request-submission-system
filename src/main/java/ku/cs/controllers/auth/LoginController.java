package ku.cs.controllers.auth;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.util.Duration;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.*;
import ku.cs.models.users.enums.UserRole;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import ku.cs.services.Modal;
import ku.cs.services.Utils;

import java.io.IOException;

public class LoginController {
    @FXML private TextField usernameTextField;
    @FXML private PasswordField passwordTextField;
    @FXML private Button loginButton;

    @FXML private Label usernameErrorLabel;
    @FXML private Label passwordErrorLabel;

    UserList userList;

    @FXML
    public void initialize() {
        userList = new UserList();

        clearErrorsLabel();
    }

    private void onStartQuerying() {
        loginButton.setDisable(true);
        loginButton.setText("กำลังดำเนินการ...");
    }

    private void onStopQuerying() {
        loginButton.setDisable(false);
        loginButton.setText("เข้าสู่ระบบ");
    }

    private void clearErrorsLabel() {
        usernameErrorLabel.setText("");
        passwordErrorLabel.setText("");
    }

    private boolean validateInputs() {
        boolean valid = true;

        String username = usernameTextField.getText().trim().toLowerCase();
        String password = passwordTextField.getText().trim();

        if (username.isEmpty()) {
            valid = false;
            usernameErrorLabel.setText("— โปรดกรอกบัญชีผู้ใช้");
        }

        if (password.isEmpty()) {
            valid = false;
            passwordErrorLabel.setText("— โปรดกรอกรหัสผ่าน");
        }

        return valid;
    }

    @FXML
    private void onClickLogin() {
        new Timeline(
                new KeyFrame(Duration.ZERO, e -> {
                    onStartQuerying();
                    clearErrorsLabel();
                }),
                new KeyFrame(Duration.seconds(0.5), ignored -> {
                    if (!validateInputs())
                        return;

                    String username = usernameTextField.getText().trim().toLowerCase();
                    String password = passwordTextField.getText().trim();

                    User user = (User)(userList.login(username, password));

                    if (user == null) {
                        FXAlert.showError( "ชื่อผู้ใช้งานหรือรหัสผ่านไม่ถูกต้อง");
                        return;
                    }

                    if (!user.getStatus()) {
                        FXAlert.showError("บัญชีของคุณถูกระงับโปรดติดต่อผู้ดูแลระบบ");
                        return;
                    }

                    Credential.set(username);

                    boolean isNeverLogin = user.getLastLogin() == 0;

                    try {
                        user.setLastLogin(Utils.getTimestampNow());
                        userList.saveAll();

                        switch (user.getRole()) {
                            case ADVISOR, FACULTY_STAFF, DEPARTMENT_STAFF:
                                if (isNeverLogin) {
                                    FXRouter.goTo("setup-new-password");
                                    break;
                                }

                            default:
                                Utils.goToMainPageOfRole(user.getRole());
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }),
                new KeyFrame(Duration.seconds(0.5), ignored -> onStopQuerying())
        ).playFromStart();
    }

    @FXML
    private void onClickRegister() throws IOException {
        FXRouter.goTo("register");
    }
}
