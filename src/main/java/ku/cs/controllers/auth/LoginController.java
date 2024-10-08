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
                    String username = usernameTextField.getText().trim().toLowerCase();
                    String password = passwordTextField.getText().trim();

                    if (!validateInputs()) {
                        return;
                    }

                    try {
                        User user = userList.login(username, password);

                        Credential.set(username);
                        user.setLastLogin(Utils.getTimestampNow());

                        userList.saveAll();

                        if (
                                user.isRole(
                                        UserRole.ADVISOR,
                                        UserRole.FACULTY_STAFF,
                                        UserRole.DEPARTMENT_STAFF
                                ) &&
                                user.getLastLogin() == 0
                        )
                            FXRouter.goTo("setup-new-password");
                        else
                            Utils.goToMainPageOfRole(user.getRole());

                    } catch (IllegalArgumentException e) {
                        FXAlert.showWarning(e.getMessage());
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
