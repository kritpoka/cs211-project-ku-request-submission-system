package ku.cs.controllers.admins.staffs;

import com.dustinredmond.fxalert.FXAlert;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.*;
import ku.cs.models.users.types.Role;
import ku.cs.models.users.types.Staff;
import ku.cs.services.FXRouter;
import ku.cs.services.Modal;
import ku.cs.services.Utils;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public class StaffListController {
    @FXML TextField SearchTextField;
    @FXML MenuButton FilterMenuButton;

    @FXML TableView<User> Table;
    @FXML TableColumn<User, ImageView> ProfileImageColumn;
    @FXML TableColumn<User, String> UsernameColumn;
    @FXML TableColumn<User, String> RoleColumn;
    @FXML TableColumn<User, String> FacultyNameColumn;
    @FXML TableColumn<User, String> DepartmentNameColumn;
    @FXML TableColumn<User, String> AdvisorCodeColumn;

    private final Map<String, Role> filters = new LinkedHashMap<>() {
        {
            put("ทั้งหมด", null);
            put("อาจารย์", Role.ADVISOR);
            put("เจ้าหน้าที่ภาควิชา", Role.DEPARTMENT_STAFF);
            put("เจ้าหน้าที่คณะ", Role.FACULTY_STAFF);
        }
    };

    private Role selectedRoleFilter;

    private UserList userList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    @FXML
    public void initialize() {
        userList = new UserList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        // inits
        setTableViewData();

        // listeners
        initTableViewListener();
        initTextFieldListener();
        initMenuButtonListener();
    }

    private void setTableViewData() {
        ProfileImageColumn.setCellValueFactory(data -> {
            ImageView imageView = new ImageView();

            Utils.setImageView(imageView,
                    data.getValue().getProfileImage(),
                    24,
                    24,
                    10
            );

            return new SimpleObjectProperty<>(imageView);
        });
        UsernameColumn.setCellValueFactory(new PropertyValueFactory<User, String>("username"));
        RoleColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getRoleLabel());
        });
        FacultyNameColumn.setCellValueFactory(data -> {
            String facultyCode = ((Staff) data.getValue()).getFacultyCode();

            if (facultyCode == null)
                return new SimpleStringProperty("-");

            Faculty faculty = facultyList.findFacultyByCode(facultyCode);

            return new SimpleStringProperty(faculty != null ? ("คณะ" + faculty.getName()) : "-");
        });
        DepartmentNameColumn.setCellValueFactory(data -> {
            String departmentCode = ((Staff) data.getValue()).getDepartmentCode();

            if (departmentCode == null)
                return new SimpleStringProperty("-");

            Department department = departmentList.findDepartmentByCode(departmentCode);

            return new SimpleStringProperty("ภาควิชา" + department.getName());
        });

        AdvisorCodeColumn.setCellValueFactory(data -> {
            if (!(data.getValue() instanceof Advisor advisor))
                    return new SimpleStringProperty("-");

            return new SimpleStringProperty(advisor.getAdvisorCode());
        });
        Table.getItems().clear();

        String keyword = SearchTextField.getText().trim();

        for (Object obj : userList.getUsers())  {
            User user = (User)obj;

            if (user.isRole(Role.FACULTY_STAFF) || user.isRole(Role.DEPARTMENT_STAFF) || user.isRole(Role.ADVISOR))
                if (user.isRole(selectedRoleFilter) && user.isUsernameContains(keyword))
                    Table.getItems().add(user);
        }
    }

    private void reloadUserList() {
        userList = new UserList();
    }

    private void initTableViewListener() {
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<User>() {
            @Override
            public void changed(ObservableValue<? extends User> observable, User oldValue, User newValue) {
                try {
                    FXRouter.goTo("admin/edit-staff", newValue.getUsername());
                } catch (IOException e) {
                    FXAlert.showException(e, "เกิดข้อผิดพลาด", "");
                }
            }
        });
    }

    private void initTextFieldListener() {
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                reloadUserList();
                setTableViewData();
            }
        });
    }

    private void initMenuButtonListener() {
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String role = ((MenuItem)e.getSource()).getText();

                selectedRoleFilter = filters.get(role);
                FilterMenuButton.setText(role);

                reloadUserList();
                setTableViewData();
            }
        };

        for (Map.Entry<String, Role> filter : filters.entrySet()) {
            MenuItem item = new MenuItem(filter.getKey());

            item.setOnAction(event);
            FilterMenuButton.getItems().add(item);
        }
    }

    @FXML
    private void onClickAddStaff() {
        Modal.create("/ku/cs/views/admins/staffs/add-staff-view.fxml");
        Modal.getStage().setOnHiding(e -> {
            reloadUserList();
            setTableViewData();
        });
    }
}
