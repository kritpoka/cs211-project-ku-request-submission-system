package ku.cs.controllers.advisors;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class RequestApproveListController {
    @FXML
    private void onClickDetail() throws IOException {
        FXRouter.goTo("advisor/request-approve-detail");
    }
}
