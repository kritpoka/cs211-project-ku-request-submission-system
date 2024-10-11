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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.comparators.RequestUpdateAtComparator;
import ku.cs.services.filters.requests.FilterRequestByStudentId;

import java.io.IOException;
import java.util.List;

public class StudentDetailController {
    @FXML private Label StudentIdLabel;
    @FXML private Label NameLabel;
    @FXML private Label LastLoginLabel;
    @FXML private ImageView UserImageView;
    @FXML private TableView<Request> Table;
    @FXML private TableColumn<Request, Integer> IdColumn;
    @FXML private TableColumn<Request, String> TypeColumn;
    @FXML private TableColumn<Request, Object> StatusColumn;
    @FXML private TableColumn<Request, Object> DetailColumn;
    @FXML private TableColumn<Request, String> DateTimeColumn;

    private UserList userList;
    private Student student;
    private RequestList requestList;
    private String studentId;

    @FXML
    public void initialize() {
        studentId = (String)FXRouter.getData();
        userList = new UserList();
        student = (Student)userList.findByStudentId(studentId);
        requestList = new RequestList();

        setStudentInfo();
        setTableViewData();
        initTableViewListener();
    }

    private void setStudentInfo() {
        StudentIdLabel.setText(student.getStudentId());
        NameLabel.setText(student.getFullName());
        Utils.setImageView(UserImageView, student.getProfileImage(), 128, 128, 10);
        LastLoginLabel.setText(Utils.getDateTimeFormatter(student.getLastLogin()));
    }

    private void setTableViewData() {
        IdColumn.setCellValueFactory(data -> {
            return new SimpleIntegerProperty(Table.getItems().indexOf(data.getValue()) + 1).asObject();
        });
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
        DetailColumn.setCellValueFactory(data -> {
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
        DateTimeColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(Utils.getDateTimeFormatter(data.getValue().getUpdatedAt()));
        });

        requestList.sort(new RequestUpdateAtComparator());

        List<Object> requests = requestList.getRequests(new FilterRequestByStudentId(studentId));

        Table.getItems().clear();
        for (Object obj : requests) {
            Table.getItems().add((Request)obj);
        }
    }

    private void initTableViewListener() {
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Request>() {
            @Override
            public void changed(ObservableValue<? extends Request> observable, Request oldValue, Request newValue) {
                try {
                    String parameters = String.join("|",
                            newValue.getId(),
                            "advisor/student-detail"
                    );
                    FXRouter.goTo("student/request-detail", parameters);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    @FXML
    private void onClickBack() throws IOException {
        FXRouter.goTo("advisor/student-list");
    }
}
