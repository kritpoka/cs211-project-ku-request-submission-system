package ku.cs.controllers.admins;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;

import java.util.ArrayList;

public class FacultiesManagementController {
    @FXML TextField SearchTextField;
    @FXML TableView<Faculty> Table;
    @FXML TableColumn<Faculty, String> FacultyCodesColumn;
    @FXML TableColumn<Faculty, String> FacultyNamesColumn;
    @FXML TableColumn<Faculty, Integer> DepartmentAmountsColumn;
    @FXML TableColumn<Faculty, Object> MoreButtonsColumn;

    @FXML TextField FacultyCodeTextField;
    @FXML TextField FacultyNameTextField;

    private FacultyList facultyList;
    private DepartmentList departmentList;
    private Faculty selectedFaculty;

    @FXML
    public void initialize() {
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        // inits
        setTableViewData(facultyList.getFaculties());
        clearSelectedFacultyInfo();

        // listeners
        initTableViewListener();
        initTextFieldListener();
    }

    private void setTableViewData(ArrayList<Faculty> faculties) {
        FacultyCodesColumn.setCellValueFactory(new PropertyValueFactory<>("code"));
        FacultyNamesColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        DepartmentAmountsColumn.setCellValueFactory(data -> {
            return new SimpleIntegerProperty(
                    departmentList
                            .getDepartmentsByFacultyCode(
                                    data.getValue().getCode()
                            )
                            .size()
            ).asObject();
        });

        Table.getItems().clear();

        for (Faculty faculty : faculties)  {
            if (faculty.isFacultyNameContains(SearchTextField.getText()))
                Table.getItems().add(faculty);
        }
    }

    private void reloadTableViewData() {
        facultyList = new FacultyList();
        setTableViewData(facultyList.getFaculties());
    }

    private void initTableViewListener() {
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Faculty>() {
            @Override
            public void changed(ObservableValue<? extends Faculty> observable, Faculty oldValue, Faculty newValue) {
                if (newValue == null) {
                    selectedFaculty = null;
                    clearSelectedFacultyInfo();
                } else {
                    selectedFaculty = newValue;
                    setSelectedFacultyInfo();
                }
            }
        });
    }

    private void setSelectedFacultyInfo() {
        FacultyCodeTextField.setText(selectedFaculty.getCode());
        FacultyNameTextField.setText(selectedFaculty.getName());
    }

    private void clearSelectedFacultyInfo() {
        selectedFaculty = null;
        FacultyCodeTextField.setText("");
        FacultyNameTextField.setText("");
    }

    private void initTextFieldListener() {
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                reloadTableViewData();
            }
        });
    }

    @FXML
    private void onClickUpdateButton() {
        if (selectedFaculty == null)
            return;

        facultyList.changeFacultyDataByCode(
                selectedFaculty.getCode(),
                FacultyCodeTextField.getText().trim().toUpperCase(),
                FacultyNameTextField.getText().trim()
        );

        facultyList.save();
        clearSelectedFacultyInfo();
        reloadTableViewData();
    }
}
