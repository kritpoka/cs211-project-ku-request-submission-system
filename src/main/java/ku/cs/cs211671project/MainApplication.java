package ku.cs.cs211671project;

import javafx.application.Application;
import javafx.stage.Stage;
import ku.cs.models.users.UserList;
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

        // auth
        FXRouter.when("login", viewPath + "auth/login-view.fxml");

        // general
        FXRouter.when("account-setting", viewPath + "accounts/setting-view.fxml");

        // student
        FXRouter.when("student/create-request-form", viewPath + "students/create-request-form-view.fxml");
        FXRouter.when("student/request-list", viewPath + "students/request-list-view.fxml");

        // admin
        FXRouter.when("admin/dashboard", viewPath + "admins/dashboard-view.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}