package ku.cs.cs211671project;

import javafx.application.Application;
import javafx.stage.Stage;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXRouter.bind(this, stage, "CS211 Project", 1366, 768);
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
        FXRouter.when("student/request-list", viewPath + "students/request-follow-list-view.fxml");
        FXRouter.when("student/request-list-detail", viewPath + "students/request-follow-detail-view.fxml");

        // advisor
        FXRouter.when("advisor/request-approve-list", viewPath + "advisors/request-approve-list-view.fxml");
        FXRouter.when("advisor/request-approve-detail", viewPath + "advisors/request-approve-detail-view.fxml");
        FXRouter.when("advisor/student-list", viewPath + "advisors/student-list-view.fxml");
        FXRouter.when("advisor/student-detail", viewPath + "advisors/student-detail-view.fxml");

        // department
        FXRouter.when("department/request-list", viewPath + "departments/approve-request-list.fxml");
        FXRouter.when("department/student-list", viewPath + "departments/advisee-list-view.fxml");
        FXRouter.when("department/request-detail", viewPath + "departments/request-detail-view.fxml");
        FXRouter.when("department/student-detail", viewPath + "departments/student-detail-view.fxml");
        FXRouter.when("department/student-add", viewPath + "departments/student-add-view.fxml");

        //faculty
        FXRouter.when("faculty/request-list", viewPath + "faculties/request-list-view.fxml");
        FXRouter.when("faculty/request-detail", viewPath + "faculties/request-detail-view.fxml");

        // admin
        FXRouter.when("admin/dashboard", viewPath + "admins/dashboard-view.fxml");
        FXRouter.when("admin/users-management", viewPath + "admins/users-management-view.fxml");
        FXRouter.when("admin/faculties-management", viewPath + "admins/faculties-management-view.fxml");
        FXRouter.when("admin/departments-management", viewPath + "admins/departments-management-view.fxml");
        FXRouter.when("admin/staffs-management", viewPath + "admins/staffs-management-view.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}