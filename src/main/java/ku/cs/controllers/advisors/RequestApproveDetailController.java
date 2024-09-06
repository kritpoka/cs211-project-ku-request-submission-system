package ku.cs.controllers.advisors;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class RequestApproveDetailController {
    @FXML
    private void onClickBack() throws IOException {
        FXRouter.goTo("advisor/request-approve-list");
    }
}
