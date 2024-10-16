package ku.cs.controllers.advisors;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import ku.cs.models.requests.RequestList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.filters.requests.FilterRequestByStudentId;
import ku.cs.services.filters.users.FilterUserByAdvisorCode;
import ku.cs.services.filters.users.FilterUserByRole;
import ku.cs.services.filters.users.FilterUserByStudentId;

import java.io.IOException;
import java.util.List;

public class StudentListController {
    @FXML private TextField SearchTextField;
    @FXML private TableView<Student> Table;
    @FXML private TableColumn<Student, Integer> IdColumn;
    @FXML private TableColumn<Student, ImageView> ProfileImageColumn;
    @FXML private TableColumn<Student, String> StudentIDColumn;
    @FXML private TableColumn<Student, String> FullNameColumn;
    @FXML private TableColumn<Student, String> EmailColumn;
    @FXML private TableColumn<Student, Integer> RequestCountColumn;

    UserList userList;
    Advisor user;
    RequestList requestList;

    @FXML
    public void initialize() {
        userList = new UserList();
        user = (Advisor) userList.findByUsername(Credential.getUsername());
        requestList = new RequestList();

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
        ProfileImageColumn.setCellValueFactory(data -> {
            javafx.scene.image.ImageView imageView = new javafx.scene.image.ImageView();

            Utils.setImageView(imageView,
                    data.getValue().getProfileImage(),
                    24,
                    24,
                    10
            );

            return new SimpleObjectProperty<>(imageView);
        });
        StudentIDColumn.setCellValueFactory(new PropertyValueFactory<Student, String>("studentId"));
        FullNameColumn.setCellValueFactory(new PropertyValueFactory<Student, String>("fullName"));
        EmailColumn.setCellValueFactory(new PropertyValueFactory<Student, String>("email"));
        RequestCountColumn.setCellValueFactory(data -> {
            return new SimpleIntegerProperty(requestList.getRequests(
                    new FilterRequestByStudentId(data.getValue().getStudentId())
            ).size()).asObject();
        });

        String keyword = SearchTextField.getText().trim();
        List<Object> students = userList.getUsers(
                new FilterUserByRole(UserRole.STUDENT),
                new FilterUserByStudentId(keyword, true),
                new FilterUserByAdvisorCode(user.getAdvisorCode())
        );

        Table.getItems().clear();
        for (Object obj : students)
            Table.getItems().add((Student) obj);
    }

    private void initTableViewListener() {
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>() {
            @Override
            public void changed(ObservableValue<? extends Student> observable, Student oldValue, Student newValue) {
                try {
                    FXRouter.goTo("advisor/student-detail", newValue.getStudentId());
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
        FXRouter.goTo("advisor/student-detail");
    }
}
