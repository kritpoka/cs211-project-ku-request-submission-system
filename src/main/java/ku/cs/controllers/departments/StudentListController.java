package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class StudentListController {
//    @FXML
//    private void onClickAddStudent() throws IOException {
//        FXRouter.goTo("department/student-add");
//    }

    @FXML
    private void onClickAddStudent() throws IOException {
        FXRouter.goTo("department/student-add");
    }

    @FXML
    private void onClickStudentDetail() throws IOException {
        FXRouter.goTo("department/student-detail");
    }
}

