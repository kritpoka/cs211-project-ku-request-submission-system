package ku.cs.controllers.faculties;

import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import ku.cs.models.faculties.Faculty;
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
    @FXML TextField SearchTextField;
    @FXML TableView<Approver> Table;
    @FXML TableColumn<Approver, String> FullNameColumn;
    @FXML TableColumn<Approver, String> PositionColumn;
    @FXML TableColumn<Approver, String> FacultyNamesColumn;

    @FXML TextField FirstNameTextField;
    @FXML TextField LastNameTextField;
    @FXML ComboBox<ApproverRole> PositionListComboBox;

    private UserList userList;
    private ApproverList approverList;
    private Approver selectedApprover;
    private Personnel user;

    @FXML
    public void initialize() {
        userList = new UserList();
        approverList = new ApproverList();
        user = (Personnel) userList.findByUsername(Credential.getUsername());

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
        List<Approver> approvers = approverList.getApproversByFaculty(
                user.getFaculty(),
                new FilterApproverByFullName(keyword, true)
        );

        for (Approver approver : approvers)  {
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
        FirstNameTextField.setText(selectedApprover.getFirstName());
        LastNameTextField.setText(selectedApprover.getLastName());
    }

    private void clearSelectedApproverInfo() {
        selectedApprover = null;
        FirstNameTextField.setText("");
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

        if (!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try {
            approverList.updateApproverById(
                    FirstNameTextField.getText(),
                    LastNameTextField.getText(),
                    PositionListComboBox.getSelectionModel().getSelectedItem(),
                    selectedApprover.getId()
            );

            reloadApproverList();
            setTableViewData();
            clearSelectedApproverInfo();
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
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
