package ku.cs.controllers.departments;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;
import ku.cs.services.Modal;
import ku.cs.services.Utils;
import ku.cs.services.filters.users.FilterUserByRole;
import ku.cs.services.filters.users.FilterUserByStudentId;

import java.io.IOException;
import java.util.List;

public class StudentListController {
    private UserList userList;
    private Student student;

    @FXML private TableColumn<Student, ImageView> ProfileImage;

    @FXML private TextField SearchTextField;

    @FXML private TableView<Student> studentListTableView;

    @FXML private TableColumn<Student, String> studentId;

    @FXML private TableColumn<Student, String> name;

    @FXML private TableColumn<Student, String> email;

    @FXML private TableColumn<Student, String> department;

    @FXML private TableColumn<Student, String> advisor;

    @FXML
    void initialize(){
        userList = new UserList();
        setTableView();

        initTextFieldListener();

        studentListTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>(){
            @Override
            public void changed(ObservableValue observable, Student oldValue, Student newValue) {
                if (newValue != null) {
                    try {
                        // FXRouter.goTo สามารถส่งข้อมูลไปยังหน้าที่ต้องการได้ โดยกำหนดเป็น parameter ที่สอง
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
        department.setCellValueFactory(data -> {
            return new SimpleStringProperty(data
                    .getValue()
                    .getDepartment()
                    .getName()
            );
        });
        advisor.setCellValueFactory(cellData -> {
            Advisor advisor = cellData.getValue().getAdvisor();
            return new SimpleStringProperty(advisor == null ? "ไม่ระบุ" : advisor.getFullName());
        });


        String keyword = SearchTextField.getText();
        List<Object> users = userList.getUsers(
                new FilterUserByRole(UserRole.STUDENT),
                new FilterUserByStudentId(keyword, true)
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

    @FXML
    private void onClickAddStudent() throws IOException {
//        FXRouter.goTo("department/student-add");
        Modal.create("/ku/cs/views/departments/student-add-view.fxml");
        Modal.getStage().setOnHiding(e -> {
            reloadUserList();
            setTableView();
        });

    }
}

