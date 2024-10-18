package ku.cs.controllers.faculties;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.UserList;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.filters.requests.FilterRequestByFaculty;
import ku.cs.services.filters.requests.FilterRequestByStatusDetail;
import ku.cs.services.filters.requests.FilterRequestByStudentId;
import ku.cs.services.filters.requests.FilterRequestByTypeLabel;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class RequestListController {
    @FXML private TextField SearchTextField;
    @FXML private TableView<Request> RequestListTableView;
    @FXML private TableColumn<Request, Integer> IdColumn;
    @FXML private TableColumn<Request, String> RequestTypeColumn;
    @FXML private TableColumn<Request, String> RequestStudentIdColumn;
    @FXML private TableColumn<Request, String> RequestStudentNameColumn;
    @FXML private TableColumn<Request, Object> RequestStatusColumn;
    @FXML private TableColumn<Request, String> UpdateAtColumn;

    private RequestList requestList;
    private UserList userList;
    private Personnel personnel;

    @FXML
    void initialize() {
        requestList = new RequestList();
        userList = new UserList();
        personnel = (Personnel) userList.findByUsername(Credential.getUsername());

        setTableView();
        initTextFieldListener();
        initTableViewListener();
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
        RequestStudentIdColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getStudent().getStudentId());
        });
        RequestStudentNameColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getStudent().getFullName());
        });
        RequestStatusColumn.setCellValueFactory(data -> {
            Label label = new Label("รอดำเนินการ");
            label.getStyleClass().add("text-sm");
            label.getStyleClass().add("badge-primary");

            return new SimpleObjectProperty<>(label);
        });
        UpdateAtColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(
                    Utils.getDateTimeFormatter(data.getValue().getUpdatedAt())
            );
        });

        String keyword = SearchTextField.getText().trim();
        List<Object> requests = requestList.getRequests(
                new FilterRequestByStatusDetail(RequestStatusDetail.PENDING_TO_DEAN),
                new FilterRequestByFaculty(personnel.getFaculty()),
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
                    FXRouter.goTo("faculty/request-detail", newValue.getId());
                }catch(IOException e){
                    throw new RuntimeException(e);
                }
            }
        });
    }
}

