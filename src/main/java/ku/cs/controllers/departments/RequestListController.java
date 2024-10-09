package ku.cs.controllers.departments;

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
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.comparators.RequestUpdateAtComparator;
import ku.cs.services.filters.requests.FilterRequestByStatus;
import ku.cs.services.filters.requests.FilterRequestByStatusDetail;
import ku.cs.services.filters.requests.FilterRequestByTypeLabel;

import javax.swing.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RequestListController {
    private RequestList requestList;
    private RequestStatus selectedRequestStatus;

    private Map<String, RequestStatus> filters;

    @FXML private TextField SearchTextField;
    @FXML private MenuButton FilterMenuButton;

    @FXML private TableView<Request> RequestListTableView;
    @FXML private TableColumn<Request, String> RequestIdColumn;
    @FXML private TableColumn<Request, String> RequestTypeColumn;
    @FXML private TableColumn<Request, Object> RequestStatusColumn;
    @FXML private TableColumn<Request, Object> RequestDescriptionColumn;
    @FXML private TableColumn<Request, String> CreatedAtColumn;

    @FXML
    void initialize() {
        requestList = new RequestList();
        filters = new HashMap<>();

        setTableView();
        setFilterMenuButton();
        initTableViewListener();
        initTextFieldListener();
    }

    private void setTableView() {
        RequestIdColumn.setCellValueFactory(new PropertyValueFactory<Request, String>("id"));
        RequestTypeColumn.setCellValueFactory(new PropertyValueFactory<Request, String>("typeLabel"));

        RequestStatusColumn.setCellValueFactory(data -> {
            Request request = data.getValue();
            ku.cs.models.requests.enums.RequestStatus status = request.getStatus();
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

        RequestDescriptionColumn.setCellValueFactory(data -> {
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

        CreatedAtColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(Utils.getDateTimeFormatter(data.getValue().getUpdatedAt()));
        });

        requestList.sort(new RequestUpdateAtComparator());

        String keyword = SearchTextField.getText().trim();
        List<Object> requests = requestList.getRequests(
                new FilterRequestByStatusDetail(RequestStatusDetail.PENDING_TO_DEPARTMENT_HEAD),
                new FilterRequestByTypeLabel(keyword)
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

    private void setFilterMenuButton(){
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String status = ((MenuItem)e.getSource()).getText();

                FilterMenuButton.setText(status);
                selectedRequestStatus = filters.get(status);

                setTableView();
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

    @FXML
    private void onClickRequestDetail() throws Exception{
        FXRouter.goTo("department/request-detail");
    }
}
