package ku.cs.controllers.advisors;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class StudentListController {
    @FXML
    private void onClickDetail() throws IOException {
        FXRouter.goTo("advisor/student-detail");
    }
}
