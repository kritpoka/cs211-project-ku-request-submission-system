package ku.cs.controllers.students;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.models.users.roles.User;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.comparators.RequestUpdateAtComparator;
import ku.cs.services.filters.requests.FilterRequestByStatus;
import ku.cs.services.filters.requests.FilterRequestByStudentId;
import ku.cs.services.filters.requests.FilterRequestByTypeLabel;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RequestListController {
    @FXML private TextField SearchTextField;
    @FXML private TableView<Request> Table;
    @FXML private TableColumn<Request, String> IDColumn;
    @FXML private TableColumn<Request, String> TypeColumn;
    @FXML private TableColumn<Request, Object> StatusColumn;
    @FXML private TableColumn<Request, Object> StatusDetailColumn;
    @FXML private TableColumn<Request, String> UpdateAtColumn;

    @FXML private MenuButton FilterMenuButton;

    private RequestList requestList;
    private UserList userList;
    private Student user;
    private RequestStatus selectedRequestStatus;

    private Map<String, RequestStatus> filters;

    @FXML
    public void initialize() {
        requestList = new RequestList();
        userList = new UserList();
        user = (Student)userList.findByUsername(Credential.getUsername());
        filters = new LinkedHashMap<>();

        setTableViewData();
        setFilterMenuButton();

        initTableViewListener();
        initTextFieldListener();
    }

    private void setTableViewData() {
        IDColumn.setCellValueFactory(new PropertyValueFactory<Request, String>("id"));
        TypeColumn.setCellValueFactory(new PropertyValueFactory<Request, String>("typeLabel"));
        StatusColumn.setCellValueFactory(data -> {
            Request request = data.getValue();
            RequestStatus status = request.getStatus();
            Label label = new Label(request.getStatusLabel());
            String styleClass = "text-sm ";

            if (status.equals(RequestStatus.NEW_REQUEST))
                styleClass = "badge-blue";
            else if (status.name().contains("ACCEPT"))
                styleClass = "badge-green";
            else
                styleClass = "badge-red";

            label.getStyleClass().add(styleClass);

            return new SimpleObjectProperty<>(label);
        });
        StatusDetailColumn.setCellValueFactory(data -> {
            Request request = data.getValue();
            RequestStatusDetail status = request.getStatusDetail();
            Label label = new Label(request.getStatusDetailLabel());
            String styleClass = "text-sm ";

            if (status.name().equals("DONE"))
                styleClass = "badge-green";
            else if (status.name().contains("REJECT"))
                styleClass = "badge-red";
            else
                styleClass = "badge-primary";

            label.getStyleClass().add(styleClass);

            return new SimpleObjectProperty<>(label);
        });
        UpdateAtColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(Utils.getDateTimeFormatter(data.getValue().getUpdatedAt()));
        });

        requestList.sort(new RequestUpdateAtComparator());

        String keyword = SearchTextField.getText().trim();
        List<Object> requests = requestList.getRequests(
                new FilterRequestByStudentId(user.getStudentId()),
                new FilterRequestByStatus(selectedRequestStatus),
                new FilterRequestByTypeLabel(keyword)
        );

        Table.getItems().clear();
        for (Object obj : requests)
            Table.getItems().add((Request) obj);
    }

    private void initTableViewListener() {
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue<? extends Request> observable, Request oldValue, Request newValue) {
                try {
                    FXRouter.goTo("student/request-detail", newValue.getId());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    private void initTextFieldListener() {
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                setTableViewData();
            }
        });
    }

    private void setFilterMenuButton() {
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String status = ((MenuItem)e.getSource()).getText();

                FilterMenuButton.setText(status);
                selectedRequestStatus = filters.get(status);

                setTableViewData();
            }
        };

        filters.put("ทั้งหมด", null);
        MenuItem defaultItem = new MenuItem();

        defaultItem.setText("ทั้งหมด");
        defaultItem.setOnAction(event);
        FilterMenuButton.getItems().add(defaultItem);

        for (RequestStatus status : RequestStatus.values()) {
            MenuItem item = new MenuItem();
            String label = Utils.getRequestStatusLabel(status);

            item.setText(label);
            item.setOnAction(event);

            filters.put(label, status);
            FilterMenuButton.getItems().add(item);
        }
    }
}
