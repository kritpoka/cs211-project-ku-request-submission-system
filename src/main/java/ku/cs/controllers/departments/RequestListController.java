package ku.cs.controllers.departments;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.departments.DepartmentRequest;
import ku.cs.models.departments.DepartmentRequestList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class RequestListController {
    private DepartmentRequestList departmentRequestList;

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
        departmentRequestList = new DepartmentRequestList();
        setTableView();

        requestListTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<DepartmentRequest>() {
            @Override
            public void changed(ObservableValue observable, DepartmentRequest oldValue, DepartmentRequest newValue){
                if (newValue != null) {
                    try {
                        // FXRouter.goTo สามารถส่งข้อมูลไปยังหน้าที่ต้องการได้ โดยกำหนดเป็น parameter ที่สอง
                        FXRouter.goTo("department/request-detail", newValue.getName());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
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
