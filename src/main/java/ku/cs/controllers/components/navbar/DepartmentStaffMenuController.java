package ku.cs.controllers.components.navbar;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class DepartmentStaffMenuController {
    @FXML
    private void onClickRequestFormList() throws IOException {
        FXRouter.goTo("department/request-list");
    }

    @FXML
    private void onClickManageStudentData() throws IOException {
        FXRouter.goTo("department/student-list");
    }

    @FXML
    private void onClickApproverList() throws IOException {
        FXRouter.goTo("department/approver-list");
    }
}
