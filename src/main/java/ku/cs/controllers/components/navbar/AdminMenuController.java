package ku.cs.controllers.components.navbar;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class AdminMenuController {
    @FXML
    private void onClickDashboard() throws IOException {
        FXRouter.goTo("admin/dashboard");
    }

    @FXML
    private void onClickUsersManagement() throws IOException {
        FXRouter.goTo("admin/users-management");
    }

    @FXML
    private void onClickFacultiesManagement() throws IOException {
        FXRouter.goTo("admin/faculties-management");
    }

    @FXML
    private void onClickDepartmentsManagement() throws IOException {
        FXRouter.goTo("admin/departments-management");
    }

    @FXML
    private void onClickStaffsManagement() throws IOException {
        FXRouter.goTo("admin/staffs-management");
    }
}
