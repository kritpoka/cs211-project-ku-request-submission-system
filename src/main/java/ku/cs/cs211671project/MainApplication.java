package ku.cs.cs211671project;

import javafx.application.Application;
import javafx.stage.Stage;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXRouter.bind(this, stage, "KU Request Submission System", 1366, 768);
        configRoutes();
        FXRouter.goTo("login");
    }

    private void configRoutes() {
        String viewPath = "ku/cs/views/";

        // auth
        FXRouter.when("login", viewPath + "auth/login-view.fxml");
        FXRouter.when("register", viewPath + "auth/register-view.fxml");
        FXRouter.when("setup-new-password", viewPath + "auth/setup-new-password.fxml");

        //about
        FXRouter.when("about-us", viewPath + "about/about-us-view.fxml");

        // general
        FXRouter.when("account-setting", viewPath + "accounts/setting-view.fxml");

        // student
        FXRouter.when("student/create-request-form", viewPath + "students/create-request-form-view.fxml");
        FXRouter.when("student/request-list", viewPath + "students/request-list-view.fxml");
        FXRouter.when("student/request-detail", viewPath + "students/request-detail-view.fxml");

        // advisor
        FXRouter.when("advisor/request-list", viewPath + "advisors/request-list-view.fxml");
        FXRouter.when("advisor/request-detail", viewPath + "advisors/request-detail-view.fxml");
        FXRouter.when("advisor/student-list", viewPath + "advisors/student-list-view.fxml");
        FXRouter.when("advisor/student-detail", viewPath + "advisors/student-detail-view.fxml");

        // department
        FXRouter.when("department/request-list", viewPath + "departments/request-list-view.fxml");
        FXRouter.when("department/student-list", viewPath + "departments/student-list-view.fxml");
        FXRouter.when("department/request-detail", viewPath + "departments/request-detail-view.fxml");
        FXRouter.when("department/student-detail", viewPath + "departments/student-detail-view.fxml");
        FXRouter.when("department/student-add", viewPath + "departments/student-add-view.fxml");
        FXRouter.when("department/approver-list", viewPath + "departments/approver-list-view.fxml");

        //faculty
        FXRouter.when("faculty/request-list", viewPath + "faculties/request-list-view.fxml");
        FXRouter.when("faculty/request-detail", viewPath + "faculties/request-detail-view.fxml");
        FXRouter.when("faculty/approver-list", viewPath + "faculties/approver-list-view.fxml");

        // admin
        FXRouter.when("admin/dashboard", viewPath + "admins/dashboards/dashboard-view.fxml");
        FXRouter.when("admin/user-list", viewPath + "admins/users/user-list-view.fxml");
        FXRouter.when("admin/faculty-list", viewPath + "admins/faculties/faculty-list-view.fxml");
        FXRouter.when("admin/department-list", viewPath + "admins/departments/department-list-view.fxml");
        FXRouter.when("admin/personnel-list", viewPath + "admins/personnels/personnel-list-view.fxml");
        FXRouter.when("admin/edit-personnel", viewPath + "admins/personnels/edit-personnel-view.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}