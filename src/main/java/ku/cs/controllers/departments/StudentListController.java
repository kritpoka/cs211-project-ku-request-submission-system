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
import javafx.scene.image.ImageView;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Modal;
import ku.cs.services.Utils;
import ku.cs.services.filters.users.FilterStudentByAdvisor;
import ku.cs.services.filters.users.FilterUserByDepartment;
import ku.cs.services.filters.users.FilterUserByRole;
import ku.cs.services.filters.users.FilterUserByStudentId;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public class StudentListController {
    private UserList userList;
    private Personnel user;

    @FXML private TableColumn<Student, ImageView> ProfileImage;

    @FXML private TextField SearchTextField;

    @FXML private TableView<Student> studentListTableView;

    @FXML private TableColumn<Student, String> studentId;

    @FXML private TableColumn<Student, String> name;

    @FXML private TableColumn<Student, String> email;

    @FXML private TableColumn<Student, String> advisor;

    @FXML private MenuButton FilterMenuButton;

    private final Map<String, FilterStudentByAdvisor.Type> filters = new LinkedHashMap<>() {
        {
            put("ทั้งหมด", FilterStudentByAdvisor.Type.ALL);
            put("ไม่มีอาจารย์ที่ปรึกษา", FilterStudentByAdvisor.Type.NO_ADVISOR);
        }
    };

    private FilterStudentByAdvisor.Type selectedFilter = FilterStudentByAdvisor.Type.ALL;

    @FXML
    void initialize(){
        userList = new UserList();
        user = (Personnel) userList.findByUsername(Credential.getUsername());
        setTableView();

        initTextFieldListener();
        setFiltersMenuButton();

        studentListTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>(){
            @Override
            public void changed(ObservableValue observable, Student oldValue, Student newValue) {
                if (newValue != null) {
                    try {
                        FXRouter.goTo("department/student-detail", newValue.getStudentId());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    private void setTableView(){
        ProfileImage.setCellValueFactory(data -> {
            ImageView imageView = new ImageView();

            Utils.setImageView(imageView,
                    data.getValue().getProfileImage(),
                    24,
                    24,
                    10
            );

            return new SimpleObjectProperty<>(imageView);
        });
        studentId.setCellValueFactory(new PropertyValueFactory<Student, String>("studentId"));
        name.setCellValueFactory(new PropertyValueFactory<Student, String>("fullName"));
        email.setCellValueFactory(new PropertyValueFactory<Student, String>("email"));
        advisor.setCellValueFactory(cellData -> {
            Advisor advisor = cellData.getValue().getAdvisor();
            return new SimpleStringProperty(advisor == null ? "ไม่ระบุ" : advisor.getFullName());
        });

        String keyword = SearchTextField.getText();
        List<Object> users = userList.getUsers(
                new FilterUserByRole(UserRole.STUDENT),
                new FilterUserByDepartment(user.getDepartment()),
                new FilterUserByStudentId(keyword, true),
                new FilterStudentByAdvisor(selectedFilter)
        );

        studentListTableView.getItems().clear();
        for (Object obj : users)
            studentListTableView.getItems().add((Student) obj);
    }

    private void reloadUserList() {
        userList = new UserList();
    }

    private void initTextFieldListener() {
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                reloadUserList();
                setTableView();
            }
        });
    }

    private void setFiltersMenuButton() {
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String status = ((MenuItem)e.getSource()).getText();

                FilterMenuButton.setText(status);
                selectedFilter = filters.get(status);

                setTableView();
            }
        };

        for (Map.Entry<String, FilterStudentByAdvisor.Type> entry : filters.entrySet()) {
            MenuItem item = new MenuItem();

            item.setText(entry.getKey());
            item.setOnAction(event);

            filters.put(entry.getKey(), entry.getValue());
            FilterMenuButton.getItems().add(item);
        }
    }

    @FXML
    private void onClickAddStudent() throws IOException {
        Modal.create("/ku/cs/views/departments/student-add-view.fxml");
        Modal.getStage().setOnHiding(e -> {
            reloadUserList();
            setTableView();
        });

    }
}

