package ku.cs.controllers.departments;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.UserList;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.comparators.RequestUpdateAtComparator;
import ku.cs.services.filters.requests.FilterRequestByDepartment;
import ku.cs.services.filters.requests.FilterRequestByStatusDetail;
import ku.cs.services.filters.requests.FilterRequestByStudentId;
import ku.cs.services.filters.requests.FilterRequestByTypeLabel;

import java.io.IOException;
import java.util.List;

public class RequestListController {
    private RequestList requestList;
    private UserList userList;
    private Personnel user;

    @FXML private TextField SearchTextField;

    @FXML private TableView<Request> RequestListTableView;
    @FXML private TableColumn<Request, Integer> IdColumn;
    @FXML private TableColumn<Request, String> RequestTypeColumn;
    @FXML private TableColumn<Request, String> StudentIDColumn;
    @FXML private TableColumn<Request, String> AuthorColumn;
    @FXML private TableColumn<Request, Object> RequestStatusColumn;
    @FXML private TableColumn<Request, String> UpdateAtColumn;

    @FXML
    void initialize() {
        requestList = new RequestList();
        userList = new UserList();
        user = (Personnel) userList.findByUsername(Credential.getUsername());

        setTableView();
        initTableViewListener();
        initTextFieldListener();
    }

    private void setTableView() {
        IdColumn.setCellValueFactory(data -> {
            return new SimpleIntegerProperty(
                    RequestListTableView
                            .getItems()
                            .indexOf(data.getValue()) + 1
            ).asObject();
        });
        RequestTypeColumn.setCellValueFactory(new PropertyValueFactory<Request, String>("typeLabel"));
        StudentIDColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getStudent().getStudentId());
        });
        AuthorColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getStudent().getFullName());
        });
        RequestStatusColumn.setCellValueFactory(data -> {
            Label label = new Label("รอดำเนินการ");
            label.getStyleClass().add("text-sm");
            label.getStyleClass().add("badge-primary");

            return new SimpleObjectProperty<>(label);
        });
        UpdateAtColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(Utils.getDateTimeFormatter(data.getValue().getUpdatedAt()));
        });

        requestList.sort(new RequestUpdateAtComparator());

        String keyword = SearchTextField.getText().trim();
        List<Object> requests = requestList.getRequests(
                new FilterRequestByStatusDetail(RequestStatusDetail.PENDING_TO_DEPARTMENT_HEAD),
                new FilterRequestByDepartment(user.getDepartment()),
                new FilterRequestByStudentId(keyword, true)
        );

        RequestListTableView.getItems().clear();
        for (Object obj : requests)
            RequestListTableView.getItems().add((Request) obj);
    }

    private void initTextFieldListener(){
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                setTableView();
            }
        });
    }

    private void initTableViewListener(){
        RequestListTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue<? extends Request> observable, Request oldValue, Request newValue) {
                try{
                    FXRouter.goTo("department/request-detail", newValue.getId());
                }catch(IOException e){
                    throw new RuntimeException(e);
                }
            }
        });
    }
}
