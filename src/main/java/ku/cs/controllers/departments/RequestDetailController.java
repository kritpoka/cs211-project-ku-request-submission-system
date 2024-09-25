package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import ku.cs.models.departments.DepartmentRequest;
import ku.cs.models.departments.DepartmentRequestList;
import ku.cs.models.users.types.Role;
import ku.cs.services.FXRouter;

public class RequestDetailController {
    @FXML ScrollPane scrollPane;

    @FXML Label NameLabel;
    @FXML Label DateTimeLabel;
    @FXML Label RoleLabel;
    @FXML Label DepartmentLabel;
    @FXML Label FacultyLabel;
    @FXML Label IdLabel;

    private DepartmentRequestList departmentRequestList;
    private DepartmentRequest departmentRequest;

    @FXML
    public void initialize() {
        departmentRequestList = new DepartmentRequestList();

        String name = (String) FXRouter.getData();
        departmentRequest = (DepartmentRequest) departmentRequestList.findByName(name);

        showRequest(departmentRequest);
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

    private void showRequest(DepartmentRequest departmentRequest){
        NameLabel.setText(departmentRequest.getName());
        DateTimeLabel.setText(departmentRequest.getDateTime());
        RoleLabel.setText(departmentRequest.getName());
        DepartmentLabel.setText(departmentRequest.getName());
        FacultyLabel.setText(departmentRequest.getName());
        IdLabel.setText(departmentRequest.getName());
    }
}
