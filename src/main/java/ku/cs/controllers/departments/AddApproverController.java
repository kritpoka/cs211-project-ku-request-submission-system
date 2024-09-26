package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.interfaces.Staff;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Credential;
import ku.cs.services.Modal;

import java.util.UUID;

public class AddApproverController {
    @FXML private TextField ApproverFirstname;
    @FXML private TextField ApproverLastname;
    @FXML private ComboBox<String> PositionListComboBox;

    private Approver approver;
    private ApproverList approverList;
    private Staff user;
    private UserList userList;

    @FXML
    public void initialize() {
        approverList = new ApproverList();
        userList = new UserList();
        user = (Staff)userList.findByUsername(Credential.getUsername());
    }

    private void clearAllTextFields(){
        ApproverFirstname.clear();
        ApproverLastname.clear();
        PositionListComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    public void onClickConfirm(){
        String firstname = ApproverFirstname.getText().trim();
        String lastname = ApproverLastname.getText().trim();
        String position = PositionListComboBox.getSelectionModel().getSelectedItem();

        if(firstname.isEmpty() || lastname.isEmpty()){
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        boolean isFullnameExist = approverList.findApproverByFullName(firstname + " " + lastname) != null;

        if(isFullnameExist){
            FXAlert.showWarning("ผู้อนุมัติมีอยู่ในระบบแล้ว");
            return;
        }

        approverList.addNewApprover(
                new Approver(
                        UUID.randomUUID().toString(),
                        firstname,
                        lastname,
                        ApproverRole.DEPARTMENT_HEAD,
                        user.getFaculty(),
                        user.getDepartment()
                )
        );

        Modal.close();
        clearAllTextFields();
    }

    @FXML
    private void onClickCancel(){
        Modal.close();
    }
}
