package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.departments.DepartmentStudent;
import ku.cs.models.departments.DepartmentStudentList;
import ku.cs.services.FXRouter;
import ku.cs.services.datasources.departments.StudentListDatasource;

import java.io.IOException;

public class StudentListController {
    private StudentListDatasource datasource;
    private DepartmentStudent departmentStudent;

    @FXML
    private TableView<DepartmentStudent> studentListTableView;

    @FXML
    private TableColumn<DepartmentStudent, String> studentId;

    @FXML
    private TableColumn<DepartmentStudent, String> name;

    @FXML
    private TableColumn<DepartmentStudent, String> email;

    @FXML
    private TableColumn<DepartmentStudent, String> department;

    @FXML
    private TableColumn<DepartmentStudent, String> advisor;

    @FXML
    void initialize(){
        setTableView();
    }

    private void setTableView(){
        studentId.setCellValueFactory(new PropertyValueFactory<DepartmentStudent, String>("studentId"));
        name.setCellValueFactory(new PropertyValueFactory<DepartmentStudent, String>("name"));
        email.setCellValueFactory(new PropertyValueFactory<DepartmentStudent, String>("email"));
        department.setCellValueFactory(new PropertyValueFactory<DepartmentStudent, String>("department"));
        advisor.setCellValueFactory(new PropertyValueFactory<DepartmentStudent, String>("advisor"));

        DepartmentStudentList departmentStudentList = new DepartmentStudentList();

        for(DepartmentStudent student : departmentStudentList.getRequests()){
            studentListTableView.getItems().add(student);
        }
    }

    @FXML
    private void onClickAddStudent() throws IOException {
        FXRouter.goTo("department/student-add");
    }

    @FXML
    private void onClickStudentDetail() throws IOException {
        FXRouter.goTo("department/student-detail");
    }
}

