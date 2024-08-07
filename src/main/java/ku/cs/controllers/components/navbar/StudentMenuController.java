package ku.cs.controllers.components.navbar;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class StudentMenuController {
    @FXML
    private void onClickCreateRequestForm() throws IOException {
        FXRouter.goTo("student-create-request-form");
    }

    @FXML
    private void onClickRequestFormList() throws  IOException {
        FXRouter.goTo("student-request-form-list");
    }
}
