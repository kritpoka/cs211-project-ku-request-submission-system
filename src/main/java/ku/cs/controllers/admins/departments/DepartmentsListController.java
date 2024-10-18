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
import ku.cs.services.Modal;
import ku.cs.services.Validator;
import ku.cs.services.converters.FacultyConverter;
import ku.cs.services.filters.faculties.FilterDepartmentByName;

import java.util.List;

public class DepartmentsListController {
    @FXML TextField SearchTextField;
    @FXML TableView<Department> Table;
    @FXML TableColumn<Department, String> DepartmentsCodeColumn;
    @FXML TableColumn<Department, String> DepartmentNamesColumn;
    @FXML TableColumn<Department, String> UnderFacultiesColumn;

    @FXML TextField DepartmentCodeTextField;
    @FXML TextField DepartmentNameTextField;
    @FXML ComboBox<Faculty> FacultyListComboBox;

    private FacultyList facultyList;
    private DepartmentList departmentList;
    private Department selectedDepartment;
    private Validator validator = new Validator();

    @FXML
    public void initialize() {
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
            Faculty faculty = facultyList.findByCode(data.getValue().getFacultyCode());

            if (faculty == null) {
                return new SimpleStringProperty("-");
            }

            return new SimpleStringProperty(faculty.getName());
        });

        String keyword = SearchTextField.getText();
        List<Department> departments = departmentList.getDepartments(
                new FilterDepartmentByName(keyword, true)
        );

        Table.getItems().clear();
        for (Department department : departments)  {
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
        FacultyListComboBox.setConverter(new FacultyConverter());

        for (Faculty faculty : facultyList.getFaculties()) {
            FacultyListComboBox.getItems().add(faculty);
        }
    }

    private void setSelectedDepartmentInfo() {
        Faculty faculty = facultyList.findByCode(selectedDepartment.getFacultyCode());

        FacultyListComboBox.setConverter(new FacultyConverter());
        FacultyListComboBox.getSelectionModel().select(faculty);
        DepartmentCodeTextField.setText(selectedDepartment.getCode());
        DepartmentNameTextField.setText(selectedDepartment.getName());
    }

    private void clearSelectedDepartmentInfo() {
        selectedDepartment = null;
        DepartmentCodeTextField.setText("");
        DepartmentNameTextField.setText("");
        FacultyListComboBox.getSelectionModel().selectFirst();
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

        if (!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;


        try
        {
            departmentList.updateDepartmentByCode(
                    DepartmentCodeTextField.getText().trim(),
                    DepartmentNameTextField.getText().trim(),
                    FacultyListComboBox.getSelectionModel().getSelectedItem(),
                    selectedDepartment.getCode()
            );

            reloadDepartmentList();
            setTableViewData();
            clearSelectedDepartmentInfo();
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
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
