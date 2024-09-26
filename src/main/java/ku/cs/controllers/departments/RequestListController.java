package ku.cs.controllers.departments;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.forms.Request;
import ku.cs.models.users.roles.User;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;


public class RequestListController {
    private RequestList requestList;

    @FXML
    private TableView<Request> RequestListTableView;

    @FXML
    private TableColumn<Request, String> RequestId;

    @FXML
    private TableColumn<Request, String> RequestType;

    @FXML
    private TableColumn<Request, String> RequestStatus;

    @FXML
    private TableColumn<Request, String> RequestDescription;

    @FXML
    private TableColumn<Request, String> AdvisorName;

    @FXML
    private TableColumn<Request, String> CreatedAt;

    @FXML
    void initialize() {
        requestList = new RequestList();

        setTableView();
    }

    private void setTableView() {
        RequestId.setCellValueFactory(new PropertyValueFactory<Request, String>("id"));
        RequestType.setCellValueFactory(data -> {
            return new SimpleStringProperty("-");
        });
        RequestStatus.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getStatusLabel());
        });
        RequestDescription.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getDescriptionLabel());
        });
        AdvisorName.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getAdvisor().getFullName());
        });
        CreatedAt.setCellValueFactory(data -> {
            return new SimpleStringProperty(Utils.getDateTimeFormatter(data.getValue().getCreatedAt()));
        });

        RequestListTableView.getItems().clear();

        for (Object obj : requestList.getRequests()) {
            Request request = (Request) obj;

            RequestListTableView.getItems().add(request);
        }
    }

    @FXML
    private void onClickRequestDetail() throws Exception{
        FXRouter.goTo("department/request-detail");
    }
}
