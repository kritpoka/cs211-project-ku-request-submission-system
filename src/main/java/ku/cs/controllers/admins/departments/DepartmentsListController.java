package ku.cs.controllers.admins.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.UserList;
import ku.cs.services.Modal;
import ku.cs.services.converters.FacultyConverter;

public class DepartmentsListController {
    @FXML TextField SearchTextField;
    @FXML TableView<Department> Table;
    @FXML TableColumn<Department, String> DepartmentsCodeColumn;
    @FXML TableColumn<Department, String> DepartmentNamesColumn;
    @FXML TableColumn<Department, String> UnderFacultiesColumn;

    @FXML TextField DepartmentCodeTextField;
    @FXML TextField DepartmentNameTextField;
    @FXML ComboBox<Faculty> FacultyListComboBox;

    private UserList userList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private Department selectedDepartment;


    @FXML
    public void initialize() {
        userList = new UserList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        setFacultiesComboBox();
        setTableViewData();
        clearSelectedDepartmentInfo();

        onTableViewSelected();
        onTextFieldChanged();
    }

    private void setTableViewData() {
        departmentList = new DepartmentList();

        DepartmentsCodeColumn.setCellValueFactory(new PropertyValueFactory<>("code"));
        DepartmentNamesColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        UnderFacultiesColumn.setCellValueFactory(data -> {
            Faculty faculty = facultyList.findFacultyByCode(data.getValue().getFacultyCode());

            if (faculty == null) {
                return new SimpleStringProperty("-");
            }

            return new SimpleStringProperty(faculty.getName());
        });

        Table.getItems().clear();

        for (Department department : departmentList.getDepartments())  {
            if (department.isDepartmentNameContains(SearchTextField.getText()))
                Table.getItems().add(department);
        }
    }

    private void reloadDepartmentList() {
        departmentList = new DepartmentList();
    }

    private void onTableViewSelected() {
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Department>() {
            @Override
            public void changed(ObservableValue<? extends Department> observable, Department oldValue, Department newValue) {
                if (newValue == null) {
                    selectedDepartment = null;
                    clearSelectedDepartmentInfo();
                } else {
                    selectedDepartment = newValue;
                    setSelectedDepartmentInfo();
                }
            }
        });
    }

    private void setFacultiesComboBox() {
        for (Faculty faculty : facultyList.getFaculties()) {
            FacultyListComboBox.getItems().add(faculty);
        }
    }

    private void setSelectedDepartmentInfo() {
        Faculty faculty = facultyList.findFacultyByCode(selectedDepartment.getFacultyCode());

        FacultyListComboBox.setConverter(new FacultyConverter());
        FacultyListComboBox.getSelectionModel().select(faculty);
        DepartmentCodeTextField.setText(selectedDepartment.getCode());
        DepartmentNameTextField.setText(selectedDepartment.getName());
    }

    private void clearSelectedDepartmentInfo() {
        selectedDepartment = null;
        DepartmentCodeTextField.setText("");
        DepartmentNameTextField.setText("");
        FacultyListComboBox.getSelectionModel().clearSelection();
    }

    private void onTextFieldChanged() {
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                reloadDepartmentList();
                setTableViewData();
            }
        });
    }

    @FXML
    private void onClickUpdateButton() {
        if (selectedDepartment == null) {
            FXAlert.showWarning("โปรดเลือกภาควิชาก่อนดำเนินการอื่น ๆ");
            return;
        }

        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if (!isConfirm)
            return;

        String code = DepartmentCodeTextField.getText();
        String name = DepartmentNameTextField.getText();
        Faculty faculty = FacultyListComboBox.getSelectionModel().getSelectedItem();

        if (code.isEmpty() || name.isEmpty() || faculty == null) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        boolean isCodeChanged = !selectedDepartment.getCode().equals(code);
        boolean isNameChanged = !selectedDepartment.getName().equals(name);

        if (isCodeChanged) {
            boolean isDepartmentCodeExist = departmentList.findDepartmentByCode(code) != null;

            if (isDepartmentCodeExist) {
                FXAlert.showWarning("รหัสภาควิชานี้มีอยู่ในระบบอยู่แล้ว");
                return;
            }
        }

        if (isNameChanged) {
            boolean isDepartmentNameExist = departmentList.findDepartmentByName(name) != null;

            if (isDepartmentNameExist) {
                FXAlert.showWarning("ชื่อภาควิชานี้มีอยู่ในระบบอยู่แล้ว");
                return;
            }
        }

        if (!code.equals(selectedDepartment.getCode())) {
            userList.setNewDepartmentCodeByDepartmentCode(code, selectedDepartment.getCode());
            userList.saveAll();
        }

        departmentList.setDepartmentByCode(
                new Department(
                        code,
                        name,
                        faculty.getCode()
                ),
                selectedDepartment.getCode()
        );
        departmentList.save();

        reloadDepartmentList();
        setTableViewData();
        clearSelectedDepartmentInfo();
    }

    @FXML
    private void onClickShowAddDepartmentModal() {
        Modal.create("/ku/cs/views/admins/departments/add-department-view.fxml");
        Modal.getStage().setOnHiding(e -> {
            reloadDepartmentList();
            setTableViewData();
        });
    }
}
