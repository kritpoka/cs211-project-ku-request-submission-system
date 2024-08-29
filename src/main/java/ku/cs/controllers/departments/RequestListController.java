package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class RequestListController {
    @FXML
    private void onClickRequestDetail() throws Exception{
        FXRouter.goTo("department/request-detail");
    }
}
