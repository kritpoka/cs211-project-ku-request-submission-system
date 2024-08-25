package ku.cs.controllers.components.navbar;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class DepartmentStaffMenuController {
    @FXML
    private void onClickRequestFormList() throws IOException {
        FXRouter.goTo("");
    }

    @FXML
    private void onClickManageStudentData() throws IOException {
        FXRouter.goTo("");
    }
}
