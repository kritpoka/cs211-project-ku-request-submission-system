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
import ku.cs.models.users.interfaces.Staff;
import ku.cs.models.users.roles.Approver;
import ku.cs.models.users.roles.User;
import ku.cs.services.Credential;
import ku.cs.services.Modal;
import ku.cs.services.converters.ApproverRoleConverter;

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
    private Staff user;

    @FXML
    void initialize() {
        approverList = new ApproverList();
        userList = new UserList();
        user = (Staff) userList.findByUsername(Credential.getUsername());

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

        for(Approver obj : approverList.getApprovers()){
            if(obj.isFullNameContain(keyword))
                Table.getItems().add(obj);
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

        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if(!isConfirm){return;}

        String firstName = FirstnameTextField.getText();
        String lastName = LastnameTextField.getText();
        ApproverRole role = RoleComboBox.getSelectionModel().getSelectedItem();

        if(firstName.isEmpty() || lastName.isEmpty()){
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        String fullName = firstName + " " + lastName;

        boolean isFullNameChanged = !selectedApprover.getFullName().equals(fullName);

        if(isFullNameChanged){
            boolean isFullNameExist = approverList.findApproverByFullName(fullName) != null;
            if(isFullNameExist){
                FXAlert.showWarning("ชื่อผู้อนุมัติมีอยู่ในระบบแล้ว");
                return;
            }
        }

        selectedApprover.setFirstName(firstName);
        selectedApprover.setLastName(lastName);
        selectedApprover.setRole(role);

        approverList.save();

        reloadApproverList();
        setTableView();
        clearSelectedApprover();
    }

}
