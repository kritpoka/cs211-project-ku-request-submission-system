package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

public class StudentDetailController {
    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("department/student-list");
    }
}
