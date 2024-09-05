package ku.cs.controllers.advisors;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class StudentLIstDetailController {
    @FXML
    private void onClickBack() throws IOException {
        FXRouter.goTo("advisor/student-list");
    }
}
