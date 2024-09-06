package ku.cs.controllers.components.navbar;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class AdvisorMenuController {
    @FXML
    private void onClickRequestFormList() throws IOException {
        FXRouter.goTo("advisor/request-approve-list");
    }

    @FXML
    private void onClickStudentList() throws IOException{
        FXRouter.goTo("advisor/student-list");
    }

}
