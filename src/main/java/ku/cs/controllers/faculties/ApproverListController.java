package ku.cs.controllers.faculties;

import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.interfaces.Staff;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Credential;
import ku.cs.services.Modal;
import ku.cs.services.converters.ApproverRoleConverter;

public class ApproverListController {
    @FXML TextField SearchTextField;
    @FXML TableView<Approver> Table;
    @FXML TableColumn<Approver, String> FullNameColumn;
    @FXML TableColumn<Approver, String> PositionColumn;
    @FXML TableColumn<Approver, String> FacultyNamesColumn;

    @FXML TextField FirstNameCodeTextField;
    @FXML TextField LastNameTextField;
    @FXML ComboBox<ApproverRole> PositionListComboBox;

    private UserList userList;
    private ApproverList approverList;
    private Approver selectedApprover;
    private Staff user;

    @FXML
    public void initialize() {
        userList = new UserList();
        approverList = new ApproverList();
        user = (Staff) userList.findByUsername(Credential.getUsername());

        setPositionListComboBox();
        setTableViewData();
        clearSelectedApproverInfo();

        onTableViewSelected();
        onTextFieldChanged();
    }

    private void setTableViewData() {
        approverList = new ApproverList();

        FullNameColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getFullName());
        });
        PositionColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getRoleLabel());
        });
        FacultyNamesColumn.setCellValueFactory(data -> {
            Faculty faculty = data.getValue().getFaculty();

            if (faculty == null) {
                return new SimpleStringProperty("-");
            }

            return new SimpleStringProperty(faculty.getName());
        });

        Table.getItems().clear();

        String keyword = SearchTextField.getText().trim();

        for (Approver approver : approverList.getFacultyApprovers())  {
            if (keyword.isEmpty() || approver.isFullNameContains(keyword))
                Table.getItems().add(approver);
        }
    }

    private void reloadApproverList() {
        approverList = new ApproverList();
    }

    private void onTableViewSelected() {
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Approver>() {
            @Override
            public void changed(ObservableValue<? extends Approver> observable, Approver oldValue, Approver newValue) {
                if (newValue == null) {
                    selectedApprover = null;
                    clearSelectedApproverInfo();
                } else {
                    selectedApprover = newValue;
                    setSelectedApproverInfo();
                }
            }
        });
    }

    private void setPositionListComboBox() {
        PositionListComboBox.setConverter(new ApproverRoleConverter("คณะ" + user.getFaculty().getName()));

        for (ApproverRole role : ApproverRole.values()) {
            if (role.toString().contains("DEAN"))
                PositionListComboBox.getItems().add(role);
        }
    }

    private void setSelectedApproverInfo() {
        FirstNameCodeTextField.setText(selectedApprover.getFirstName());
        LastNameTextField.setText(selectedApprover.getLastName());
    }

    private void clearSelectedApproverInfo() {
        selectedApprover = null;
        FirstNameCodeTextField.setText("");
        LastNameTextField.setText("");
        PositionListComboBox.getSelectionModel().selectFirst();
    }

    private void onTextFieldChanged() {
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                reloadApproverList();
                setTableViewData();
            }
        });
    }

    @FXML
    private void onClickUpdateButton() {
        if (selectedApprover == null) {
            FXAlert.showWarning("โปรดเลือกผู้อนุมัติก่อนดำเนินการอื่น ๆ");
            return;
        }

        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if (!isConfirm)
            return;

        String firstName = FirstNameCodeTextField.getText();
        String lastName = LastNameTextField.getText();
        ApproverRole role = PositionListComboBox.getSelectionModel().getSelectedItem();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        boolean isFirstNameChanged = !selectedApprover.isFirstName(firstName);
        boolean isLastNameChanged = !selectedApprover.isLastName(lastName);

        if (isFirstNameChanged || isLastNameChanged) {
            String fullName = firstName + " " + lastName;

            boolean isNameExist = (approverList.findApproverByFullName(fullName) != null);

            if (isNameExist) {
                FXAlert.showWarning("ชื่อนี้มีอยู่ในระบบอยู่แล้ว");
                return;
            }
        }

        approverList.setApproverById(
                new Approver(
                        selectedApprover.getId(),
                        firstName,
                        lastName,
                        role,
                        selectedApprover.getFaculty(),
                        selectedApprover.getDepartment()
                ),
                selectedApprover.getId()
        );
        approverList.save();

        reloadApproverList();
        setTableViewData();
        clearSelectedApproverInfo();
    }

    @FXML
    private void onClickAddApproverModal() {
        Modal.create("/ku/cs/views/faculties/add-approver-view.fxml");
        Modal.getStage().setOnHiding(e -> {
            reloadApproverList();
            setTableViewData();
        });
    }
}
