package ku.cs.controllers.students;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class RequestListController {
    @FXML
    private void onClickDetail() throws IOException {
        FXRouter.goTo("student/request-list-detail");
    }
}
