package ku.cs.controllers.auth;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.util.Duration;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.*;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;

public class LoginController {
    @FXML private TextField usernameTextField;
    @FXML private PasswordField passwordTextField;
    @FXML private Button loginButton;

    @FXML private Label usernameErrorLabel;
    @FXML private Label passwordErrorLabel;

    @FXML
    public void initialize() {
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
    private void onClickLogin() throws InterruptedException {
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

                    Object user = new UserList().login(username, password);

                    if (user == null) {
                        usernameErrorLabel.setText("บัญชีผู้ใช้ไม่ถูกต้อง");
                        passwordErrorLabel.setText("รหัสผ่านไม่ถูกต้อง");
                        return;
                    }

                    if (((User)user).getIsBanned()) {
                        usernameErrorLabel.setText("บัญชีผู้ใช้งานถูกระงับโปรดติดต่อผู้ดูแล");
                        return;
                    }

                    Credential.set(username);

                    try {
                        switch (user) {
                            case Student ignore:
                                FXRouter.goTo("student/request-list");
                                break;

                            case Advisor ignore:
                                FXRouter.goTo("advisor/request-approve-list");
                                break;

                            case DepartmentStaff ignore:
                                FXRouter.goTo("department/request-list");
                                break;

                            case FacultyStaff ignore:
                                FXRouter.goTo("faculty/request-list");
                                break;

                            case Admin ignore:
                                FXRouter.goTo("admin/dashboard");
                                break;

                            default:
                                Credential.clear();
                                throw new RuntimeException("Not found the role");
                        }
                    } catch (Exception e) {
                        throw new RuntimeException("Page not found");
                    }
                }),
                new KeyFrame(Duration.seconds(0.5), ignored -> onStopQuerying())
        ).playFromStart();
    }
}
