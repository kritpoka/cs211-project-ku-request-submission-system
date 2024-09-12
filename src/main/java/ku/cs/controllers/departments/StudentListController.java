package ku.cs.controllers.departments;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.users.StudentList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;
import ku.cs.services.datasources.users.StudentListDatasource;

import java.io.IOException;

public class StudentListController {
    private UserList userList;
    private Student student;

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

        studentListTableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Student>(){
            @Override
            public void changed(ObservableValue observable, Student oldValue, Student newValue) {
                if (newValue != null) {
                    try {
                        // FXRouter.goTo สามารถส่งข้อมูลไปยังหน้าที่ต้องการได้ โดยกำหนดเป็น parameter ที่สอง
                        FXRouter.goTo("department/student-detail", newValue.getUsername());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }

    private void setTableView(){
        studentId.setCellValueFactory(new PropertyValueFactory<Student, String>("studentId"));
        name.setCellValueFactory(new PropertyValueFactory<Student, String>("fullName"));
        email.setCellValueFactory(new PropertyValueFactory<Student, String>("email"));
        department.setCellValueFactory(new PropertyValueFactory<Student, String>("departmentCode"));
//        advisor.setCellValueFactory(new PropertyValueFactory<Student, String>("advisor"));

        for (Object obj : userList.getUsers())
            if (obj instanceof Student)
                    studentListTableView.getItems().add((Student) obj);
    }

    @FXML
    private void onClickAddStudent() throws IOException {
        FXRouter.goTo("department/student-add");
    }
}

