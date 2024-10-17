package ku.cs.controllers.advisors;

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
import ku.cs.models.requests.enums.*;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Advisor;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.comparators.*;
import ku.cs.services.filters.requests.*;

import java.io.IOException;
import java.util.List;

public class RequestListController {
    @FXML private TextField SearchTextField;
    @FXML private TableView<Request> Table;
    @FXML private TableColumn<Request, Integer> IdColumn;
    @FXML private TableColumn<Request, String> TypeColumn;
    @FXML private TableColumn<Request, String> StudentIdColumn;
    @FXML private TableColumn<Request, String> AuthorColumn;
    @FXML private TableColumn<Request, Object> StatusColumn;
    @FXML private TableColumn<Request, String> UpdateAtColumn;

    private RequestList requestList;
    private UserList userList;
    private Advisor user;

    @FXML
    public void initialize() {
        requestList = new RequestList();
        userList = new UserList();
        user = (Advisor)userList.findByUsername(Credential.getUsername());

        setTableViewData();
        initTableViewListener();
        initTextFieldListener();
    }

    private void setTableViewData() {
        IdColumn.setCellValueFactory(data -> {
            return new SimpleIntegerProperty(
                    Table
                            .getItems()
                            .indexOf(data.getValue()) + 1
            ).asObject();
        });
        TypeColumn.setCellValueFactory(new PropertyValueFactory<Request, String>("typeLabel"));
        StudentIdColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getStudent().getStudentId());
        });
        AuthorColumn.setCellValueFactory(data -> {
            return new SimpleObjectProperty<>(data.getValue().getStudent().getFullName());
        });
        StatusColumn.setCellValueFactory(data -> {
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
                new FilterRequestByStatusDetail(RequestStatusDetail.PENDING_TO_ADVISOR),
                new FilterRequestByAdvisor(user),
                new FilterRequestByStudentId(keyword, true)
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
                    FXRouter.goTo("advisor/request-detail", newValue.getId());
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

    @FXML
    private void onClickDetail() throws IOException {
        FXRouter.goTo("advisor/request-approve-detail");
    }
}
