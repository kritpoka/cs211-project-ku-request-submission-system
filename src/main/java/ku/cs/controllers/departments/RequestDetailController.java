package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class RequestDetailController {
    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("department/request-list");
    }
}
