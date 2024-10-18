package ku.cs.controllers.faculties;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.services.Credential;
import ku.cs.services.Modal;
import ku.cs.services.converters.ApproverRoleConverter;

public class AddApproverController {
    @FXML TextField FirstNameTextField;
    @FXML TextField LastNameTextField;
    @FXML ComboBox<ApproverRole> RoleListComboBox;

    private ApproverList approverList;
    private DepartmentList departmentList;
    private UserList userList;
    private Personnel user;

    @FXML
    public void initialize() {
        approverList = new ApproverList();
        departmentList = new DepartmentList();
        userList = new UserList();
        user = (Personnel) userList.findByUsername(Credential.getUsername());

        setRoleListComboBox();
    }

    private void setRoleListComboBox() {
        RoleListComboBox.setConverter(new ApproverRoleConverter(user.getFaculty().getName()));

        for(ApproverRole role : ApproverRole.values()){
            if(role.toString().contains("DEAN")){
                RoleListComboBox.getItems().add(role);
            }
        }
    }

    private void clearAllTextFields() {
        FirstNameTextField.clear();
        LastNameTextField.clear();
        RoleListComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onClickConfirm() {
        String code = FirstNameTextField.getText().trim();
        String name = LastNameTextField.getText().trim();
        ApproverRole role = RoleListComboBox.getSelectionModel().getSelectedItem();

        if (code.isEmpty() || name.isEmpty() || role == null) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        boolean isDepartmentCodeExist = departmentList.findByCode(code) != null;

        if (isDepartmentCodeExist) {
            FXAlert.showWarning("รหัสภาควิชานี้มีอยู่ในระบบอยู่แล้ว");
            return;
        }

        boolean isDepartmentNameExist = departmentList.findByName(name) != null;

        if (isDepartmentNameExist) {
            FXAlert.showWarning("ชื่อภาควิชานี้มีอยู่ในระบบอยู่แล้ว");
            return;
        }

        approverList.addNewApprover(
                FirstNameTextField.getText().trim(),
                LastNameTextField.getText().trim(),
                RoleListComboBox.getSelectionModel().getSelectedItem(),
                user.getFaculty(),
                null
        );

        Modal.close();
        clearAllTextFields();
    }

    @FXML
    private void onClickCancel() {
        Modal.close();
        clearAllTextFields();
    }
}
