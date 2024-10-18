package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Credential;
import ku.cs.services.Modal;
import ku.cs.services.converters.ApproverRoleConverter;

import java.util.UUID;

public class AddApproverController {
    @FXML private TextField ApproverFirstname;
    @FXML private TextField ApproverLastname;
    @FXML private ComboBox<ApproverRole> PositionListComboBox;

    private Approver approver;
    private ApproverList approverList;
    private Personnel user;
    private UserList userList;

    @FXML
    public void initialize() {
        approverList = new ApproverList();
        userList = new UserList();
        user = (Personnel)userList.findByUsername(Credential.getUsername());

        setPositionListComboBox();
    }

    private void clearAllTextFields(){
        ApproverFirstname.clear();
        ApproverLastname.clear();
        PositionListComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    public void onClickConfirm(){
        try {
            approverList.addNewApprover(
                    ApproverFirstname.getText().trim(),
                    ApproverLastname.getText().trim(),
                    PositionListComboBox.getSelectionModel().getSelectedItem(),
                    user.getFaculty(),
                    user.getDepartment()
            );

            Modal.close();
            clearAllTextFields();
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }

    private void setPositionListComboBox(){
        PositionListComboBox.setConverter(new ApproverRoleConverter(user.getDepartment().getName()));

        for(ApproverRole role : ApproverRole.values()){
            if(role.toString().contains("DEPARTMENT")){
                PositionListComboBox.getItems().add(role);
            }
        }
    }

    @FXML
    private void onClickCancel(){
        Modal.close();
    }
}
