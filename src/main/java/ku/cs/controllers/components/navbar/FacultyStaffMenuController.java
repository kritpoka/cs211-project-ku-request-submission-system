package ku.cs.controllers.components.navbar;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class FacultyStaffMenuController {
    @FXML
    private void onClickRequestFormList() throws IOException {
        FXRouter.goTo("faculty/request-list");
    }

    @FXML
    private void onClickManageFormList() throws IOException {
//        FXRouter.goto("");
    }

    @FXML
    private void onClickApproverManagement() throws IOException {
        FXRouter.goTo("faculty/approver-list");
    }
}
