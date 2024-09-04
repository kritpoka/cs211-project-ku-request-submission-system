package ku.cs.controllers.faculties;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class RequestDetailController {
    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("faculty/request-list");
    }
}
