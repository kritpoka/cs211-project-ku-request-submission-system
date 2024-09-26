package ku.cs.controllers.departments;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.interfaces.Staff;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Modal;

public class ApproverListController {
    @FXML private TextField SearchTextField;
    @FXML private TableView<Approver> Table;
    @FXML private TableColumn<Approver, String> FullnameApproverColumn;
    @FXML private TableColumn<Approver, String> RoleApproverColumn;
    @FXML private TableColumn<Approver, String> DepartmentApproverColumn;

    @FXML private TextField FirstnameTextField;
    @FXML private TextField LastnameTextField;
    @FXML private ComboBox<String> FacultyListComboBox;

    private Approver approver;
    private ApproverList approverList;
    private Staff user;
    private UserList userList;

    @FXML
    void initialize() {
        approverList = new ApproverList();
        userList = new UserList();
        setTableView();
    }

    private void setTableView(){
        approverList = new ApproverList();

        FullnameApproverColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        RoleApproverColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        DepartmentApproverColumn.setCellValueFactory(new PropertyValueFactory<>("department"));

        Table.getItems().clear();

        for(Object obj : approverList.getApprovers()){
            if(obj instanceof Approver){
                Table.getItems().add((Approver)obj);
            }
        }
    }

    private void reloadApproverList(){approverList = new ApproverList();}

    @FXML
    private void onClickAddApprover(){
        Modal.create("/ku/cs/views/departments/add-approver-view.fxml");
        Modal.getStage().setOnHiding(event -> {
            reloadApproverList();
            setTableView();
        });
    }

    @FXML
    private void onClickAddButton(){

    }

}
