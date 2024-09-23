package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import ku.cs.services.FXRouter;

public class RequestDetailController {
    @FXML ScrollPane scrollPane;

    @FXML
    public void initialize() {

    }

    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("department/request-list");
    }

    @FXML
    private void onClickApprove() throws Exception{

    }

    @FXML
    private void onClickReject() throws Exception{

    }
}
