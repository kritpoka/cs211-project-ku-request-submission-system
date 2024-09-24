package ku.cs.controllers.admins.faculties;

import com.dustinredmond.fxalert.FXAlert;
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
import ku.cs.models.users.UserList;
import ku.cs.services.Modal;

public class FacultyListController {
    @FXML TextField SearchTextField;
    @FXML TableView<Faculty> Table;
    @FXML TableColumn<Faculty, String> FacultyCodesColumn;
    @FXML TableColumn<Faculty, String> FacultyNamesColumn;
    @FXML TableColumn<Faculty, Integer> DepartmentAmountsColumn;
    @FXML TableColumn<Faculty, Object> MoreButtonsColumn;

    @FXML TextField FacultyCodeTextField;
    @FXML TextField FacultyNameTextField;

    private UserList userList;
    private FacultyList facultyList;
    private DepartmentList departmentList;
    private Faculty selectedFaculty;

    @FXML
    public void initialize() {
        userList = new UserList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        // inits
        setTableViewData();
        clearSelectedFacultyInfo();

        // listeners
        initTableViewListener();
        initTextFieldListener();
    }

    private void setTableViewData() {
        FacultyCodesColumn.setCellValueFactory(new PropertyValueFactory<>("code"));
        FacultyNamesColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        DepartmentAmountsColumn.setCellValueFactory(data -> {
            return new SimpleIntegerProperty(
                    departmentList
                            .getDepartments(
                                    data.getValue().getCode()
                            )
                            .size()
            ).asObject();
        });
        Table.getItems().clear();

        String keyword = SearchTextField.getText().trim();

        for (Faculty faculty : facultyList.getFaculties())  {
            if (faculty.isFacultyNameContains(keyword))
                Table.getItems().add(faculty);
        }
    }

    private void reloadFacultyList() {
        facultyList = new FacultyList();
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
                reloadFacultyList();
                setTableViewData();
            }
        });
    }

    @FXML
    private void onClickUpdateButton() {
        if (selectedFaculty == null) {
            FXAlert.showWarning("โปรดเลือกคณะก่อนดำเนินการอื่น ๆ");
            return;
        }

        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if (!isConfirm)
            return;

        String code = FacultyCodeTextField.getText().trim().toUpperCase();
        String name = FacultyNameTextField.getText().trim();

        if (code.isEmpty() || name.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        boolean isCodeChanged = !selectedFaculty.getCode().equals(code);
        boolean isNameChanged = !selectedFaculty.getName().equals(name);

        if (isCodeChanged) {
            boolean isFacultyCodeExist = facultyList.findFacultyByCode(code) != null;

            if (isFacultyCodeExist) {
                FXAlert.showWarning("รหัสคณะนี้มีอยู่ในระบบอยู่แล้ว");
                return;
            }
        }

        if (isNameChanged) {
            boolean isFacultyNameExist = facultyList.findFacultyByName(name) != null;

            if (isFacultyNameExist) {
                FXAlert.showWarning("ชื่อคณะนี้มีอยู่ในระบบอยู่แล้ว");
                return;
            }
        }

        if (!code.equals(selectedFaculty.getCode())) {
            userList.setNewFacultyCodeByFacultyCode(code, selectedFaculty.getCode());
            departmentList.setNewFacultyByFacultyCode(code, selectedFaculty.getCode());

            userList.saveAll();
            departmentList.save();
        }

        facultyList.setFacultyByCode(
                new Faculty(code, name),
                selectedFaculty.getCode()
        );
        facultyList.save();

        reloadFacultyList();
        setTableViewData();
        clearSelectedFacultyInfo();
    }

    @FXML
    private void onClickShowAddFacultyModal() {
        Modal.create("/ku/cs/views/admins/faculties/add-faculty-view.fxml");
        Modal.getStage().setOnHiding(e -> {
            reloadFacultyList();
            setTableViewData();
        });
    }
}
