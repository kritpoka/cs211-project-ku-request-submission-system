package ku.cs.controllers.auth;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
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
import ku.cs.services.Utils;

import java.io.File;
import java.io.IOException;

public class LoginController {
    @FXML private TextField UsernameTextField;
    @FXML private PasswordField PasswordTextField;
    @FXML private Button loginButton;

    UserList userList;

    @FXML
    public void initialize() {
        userList = new UserList();
    }

    private void onStartQuerying() {
        loginButton.setDisable(true);
        loginButton.setText("กำลังดำเนินการ...");
    }

    private void onStopQuerying() {
        loginButton.setDisable(false);
        loginButton.setText("เข้าสู่ระบบ");
    }

    @FXML
    private void onClickLogin() {
        new Timeline(
                new KeyFrame(Duration.ZERO, e -> {
                    onStartQuerying();
                }),
                new KeyFrame(Duration.seconds(0.5), ignored -> {
                    String username = UsernameTextField.getText().trim().toLowerCase();
                    String password = PasswordTextField.getText().trim();

                    try {
                        User user = userList.login(username, password);
                        boolean isNeverLogin = user.getLastLogin() == 0;

                        Credential.set(username);

                        if (
                                user.isRole(
                                        UserRole.ADVISOR,
                                        UserRole.FACULTY_STAFF,
                                        UserRole.DEPARTMENT_STAFF
                                ) &&
                                isNeverLogin
                        )
                            FXRouter.goTo("setup-new-password");
                        else
                        {
                            user.setLastLogin(Utils.getTimestampNow());
                            userList.saveAll();

                            Utils.goToMainPageOfRole(user.getRole());
                        }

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

    @FXML
    private void onClickDocument() throws IOException {
        String path = "data/Manual.pdf";
        File file = new File(path);

        if (!file.exists())
            return;

        if (System.getProperty("os.name").toLowerCase().contains("win"))
            new ProcessBuilder("cmd", "/c", "start", path).start();
        else if (System.getProperty("os.name").toLowerCase().contains("mac"))
            new ProcessBuilder("open", path).start();
        else
            new ProcessBuilder("xdg-open", path).start();
    }
}
