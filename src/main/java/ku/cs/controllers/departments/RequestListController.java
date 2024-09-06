package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.departments.DepartmentRequest;
import ku.cs.models.departments.DepartmentRequestList;
import ku.cs.services.FXRouter;
import ku.cs.services.datasources.departments.RequestListDatasource;

public class RequestListController {
    private RequestListDatasource datasource;
    private DepartmentRequest departmentRequest;

    @FXML
    private TableView<DepartmentRequest> requestListTableView;

    @FXML
    private TableColumn<DepartmentRequest, String> studentId;

    @FXML
    private TableColumn<DepartmentRequest, String> name;

    @FXML
    private TableColumn<DepartmentRequest, String> requestType;

    @FXML
    private TableColumn<DepartmentRequest, String> requestStatus;

    @FXML
    private TableColumn<DepartmentRequest, String> advisor;

    @FXML
    private TableColumn<DepartmentRequest, String> dateTime;

    @FXML
    void initialize() {
        setTableView();
    }

    private void setTableView(){
        studentId.setCellValueFactory(new PropertyValueFactory<DepartmentRequest, String>("studentId"));
        name.setCellValueFactory(new PropertyValueFactory<DepartmentRequest, String>("name"));
        requestType.setCellValueFactory(new PropertyValueFactory<DepartmentRequest, String>("requestType"));
        requestStatus.setCellValueFactory(new PropertyValueFactory<DepartmentRequest, String>("requestStatus"));
        advisor.setCellValueFactory(new PropertyValueFactory<DepartmentRequest, String>("advisor"));
        dateTime.setCellValueFactory(new PropertyValueFactory<DepartmentRequest, String>("dateTime"));

        DepartmentRequestList departmentRequestList = new DepartmentRequestList();

        for(DepartmentRequest request : departmentRequestList.getRequests()){
            requestListTableView.getItems().add(request);
        }
    }

    @FXML
    private void onClickRequestDetail() throws Exception{
        FXRouter.goTo("department/request-detail");
    }
}
