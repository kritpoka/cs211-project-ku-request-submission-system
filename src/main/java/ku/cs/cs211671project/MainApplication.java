package ku.cs.cs211671project;

import javafx.application.Application;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXRouter.bind(this, stage, "CS211 Project", 1240, 768);
        configRoutes();
        FXRouter.goTo("login");
    }

    private void configRoutes() {
        String viewPath = "ku/cs/views/";
        FXRouter.when("login", viewPath + "auth/login-view.fxml");
        FXRouter.when("account-setting", viewPath + "account/setting-view.fxml");


        FXRouter.when("student-create-request-form", viewPath + "student/create-request-form.fxml");
        FXRouter.when("student-request-list", viewPath + "student/request-list.fxml");

    }

    public static void main(String[] args) {
        launch();
    }
}