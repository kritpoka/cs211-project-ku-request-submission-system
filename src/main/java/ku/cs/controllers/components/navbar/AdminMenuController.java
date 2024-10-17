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
        FXRouter.goTo("admin/user-list");
    }

    @FXML
    private void onClickFacultiesManagement() throws IOException {
        FXRouter.goTo("admin/faculty-list");
    }

    @FXML
    private void onClickDepartmentsManagement() throws IOException {
        FXRouter.goTo("admin/department-list");
    }

    @FXML
    private void onClickStaffsManagement() throws IOException {
        FXRouter.goTo("admin/personnel-list");
    }
}
