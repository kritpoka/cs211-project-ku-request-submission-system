package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.faculties.Department;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Credential;
import ku.cs.services.Modal;
import ku.cs.services.converters.ApproverRoleConverter;
import ku.cs.services.filters.users.FilterApproverByFullName;

import java.util.List;

public class ApproverListController {
    @FXML private TextField SearchTextField;
    @FXML private TableView<Approver> Table;
    @FXML private TableColumn<Approver, String> FullnameApproverColumn;
    @FXML private TableColumn<Approver, String> RoleApproverColumn;
    @FXML private TableColumn<Approver, String> DepartmentApproverColumn;

    @FXML private TextField FirstnameTextField;
    @FXML private TextField LastnameTextField;
    @FXML private ComboBox<ApproverRole> RoleComboBox;

    private Approver selectedApprover;
    private ApproverList approverList;
    private UserList userList;
    private Personnel user;

    @FXML
    void initialize() {
        approverList = new ApproverList();
        userList = new UserList();
        user = (Personnel) userList.findByUsername(Credential.getUsername());

        setPositionListComboBox();
        setTableView();
        clearSelectedApprover();

        onTableViewSelected();
        initTextFieldListener();
    }

    private void setTableView(){
        approverList = new ApproverList();

        FullnameApproverColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        RoleApproverColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getRoleLabel());
        });
        DepartmentApproverColumn.setCellValueFactory(data -> {
            Department department = data.getValue().getDepartment();

            if (department == null) {
                return new SimpleStringProperty("");
            }

            return new SimpleStringProperty(department.getName());
        });

        Table.getItems().clear();

        String keyword = SearchTextField.getText();
        List<Approver> approvers = approverList.getApproversByDepartment(
                user.getDepartment(),
                new FilterApproverByFullName(keyword, true)
        );

        for(Approver approver : approvers) {
            Table.getItems().add(approver);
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

    private void initTextFieldListener(){
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                reloadApproverList();
                setTableView();
            }
        });
    }

    private void onTableViewSelected(){
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Approver>() {
            @Override
            public void changed(ObservableValue<? extends Approver> observable, Approver oldValue, Approver newValue){
                if(newValue == null){
                    selectedApprover = null;
                    clearSelectedApprover();
                }else{
                    selectedApprover = newValue;
                    setSelectedApprover();
                }
            }
        });
    }

    private void setPositionListComboBox(){
        RoleComboBox.setConverter(new ApproverRoleConverter(user.getDepartment().getName()));

        for(ApproverRole role : ApproverRole.values()){
            if(role.toString().contains("DEPARTMENT"))
                RoleComboBox.getItems().add(role);
        }
    }

    private void setSelectedApprover(){
        FirstnameTextField.setText(selectedApprover.getFirstName());
        LastnameTextField.setText(selectedApprover.getLastName());
        RoleComboBox.getSelectionModel().select(selectedApprover.getRole());
    }

    private void clearSelectedApprover(){
        selectedApprover = null;
        FirstnameTextField.setText("");
        LastnameTextField.setText("");
        RoleComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onClickAddButton(){
        if(selectedApprover == null){
            FXAlert.showWarning("โปรดเลือกผู้อนุมัติก่อนดำเนินการใด ๆ");
            return;
        }

        if(!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try {
            approverList.updateApproverById(
                    FirstnameTextField.getText(),
                    LastnameTextField.getText(),
                    RoleComboBox.getSelectionModel().getSelectedItem(),
                    selectedApprover.getId()
            );

            reloadApproverList();
            setTableView();
            clearSelectedApprover();
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }

}
