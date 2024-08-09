package ku.cs.controllers.auth;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class LoginController {
    @FXML private TextField usernameTextField;
    @FXML private PasswordField passwordTextField;

    @FXML private Label usernameErrorLabel;
    @FXML private Label passwordErrorLabel;

    @FXML
    public void initialize() {
        clearErrorsLabel();
    }

    @FXML
    private void onClickLogin() throws IOException {
        clearErrorsLabel();

        if (isErrorInputs())
            return;

        FXRouter.goTo("student-create-request-form");
    }

    private void clearErrorsLabel() {
        usernameErrorLabel.setText("");
        passwordErrorLabel.setText("");
    }

    private boolean isErrorInputs() {
        boolean isError = false;

        if (usernameTextField.getText().isEmpty()) {
            isError = true;
            usernameErrorLabel.setText("ข้อมูลไม่ครบถ้วน");
        }

        if(passwordTextField.getText().isEmpty()) {
            isError = true;
            passwordErrorLabel.setText("ข้อมูลไม่ครบถ้วน");
        }

        return isError;
    }
}
