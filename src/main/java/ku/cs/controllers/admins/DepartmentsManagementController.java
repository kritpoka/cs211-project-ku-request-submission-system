package ku.cs.controllers.admins;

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

public class DepartmentsManagementController {
    @FXML TextField SearchTextField;
    @FXML TableView<Department> Table;
    @FXML TableColumn<Department, String> DepartmentsCodeColumn;
    @FXML TableColumn<Department, String> DepartmentNamesColumn;
    @FXML TableColumn<Department, String> UnderFacultiesColumn;

    @FXML TextField DepartmentCodeTextField;
    @FXML TextField DepartmentNameTextField;
    @FXML ComboBox<String> FacultyListComboBox;

    private FacultyList facultyList;
    private DepartmentList departmentList;
    private Department selectedDepartment;


    @FXML
    public void initialize() {
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        // inits
        setFacultiesComboBoxData();
        setTableViewData();
        clearSelectedDepartmentInfo();

        // listeners
        initTableViewListener();
        initTextFieldListener();
        initFacultiesComboBoxListener();
    }

    private void setTableViewData() {
        departmentList = new DepartmentList();

        DepartmentsCodeColumn.setCellValueFactory(new PropertyValueFactory<>("code"));
        DepartmentNamesColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        UnderFacultiesColumn.setCellValueFactory(data -> {
            Faculty faculty = facultyList.findFacultyByCode(data.getValue().getFacultyCode());

            return new SimpleStringProperty(faculty.getName());
        });

        Table.getItems().clear();

        for (Department department : departmentList.getDepartments())  {
            if (department.isDepartmentNameContains(SearchTextField.getText()))
                Table.getItems().add(department);
        }
    }

    private void initTableViewListener() {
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

    private void setFacultiesComboBoxData() {
        for (Faculty faculty : facultyList.getFaculties())
            FacultyListComboBox.getItems().add(faculty.getName());
    }

    private void initFacultiesComboBoxListener() {
        FacultyListComboBox.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (item == null || empty) {
                    setText(FacultyListComboBox.getPromptText());
                } else {
                    setText(item);
                }
            }
        });
    }

    private void setSelectedDepartmentInfo() {
        DepartmentCodeTextField.setText(selectedDepartment.getCode());
        DepartmentNameTextField.setText(selectedDepartment.getName());
        FacultyListComboBox.getSelectionModel().select(
                facultyList.findFacultyByCode(selectedDepartment.getFacultyCode()).getName()
        );
    }

    private void clearSelectedDepartmentInfo() {
        selectedDepartment = null;
        DepartmentCodeTextField.setText("");
        DepartmentNameTextField.setText("");
        FacultyListComboBox.getSelectionModel().clearSelection();
    }

    private void initTextFieldListener() {
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                setTableViewData();
            }
        });
    }

    @FXML
    private void onClickUpdateButton() {
        if (selectedDepartment == null)
            return;

        Faculty newFaculty = facultyList.findFacultyByName(
                FacultyListComboBox.getSelectionModel().getSelectedItem()
        );

        departmentList.changeDepartmentDataByCode(
                selectedDepartment.getCode(),
                DepartmentCodeTextField.getText(),
                DepartmentNameTextField.getText(),
                newFaculty.getCode()
        );
        departmentList.save();

        setTableViewData();
        clearSelectedDepartmentInfo();
    }
}
