package ku.cs.controllers.faculties;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class RequestListController {
    @FXML
    private void onClickRequestDetail() throws Exception{
        FXRouter.goTo("faculty/request-detail");
    }
}

