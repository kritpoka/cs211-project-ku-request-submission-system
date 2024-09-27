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
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.interfaces.Staff;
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

    private final Map<String, UserRole> filters = new LinkedHashMap<>() {
        {
            put("ทั้งหมด", null);
            put("อาจารย์", UserRole.ADVISOR);
            put("เจ้าหน้าที่ภาควิชา", UserRole.DEPARTMENT_STAFF);
            put("เจ้าหน้าที่คณะ", UserRole.FACULTY_STAFF);
        }
    };

    private UserRole selectedUserRoleFilter;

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
            Faculty faculty = ((Staff) data.getValue()).getFaculty();

            if (faculty == null)
                return new SimpleStringProperty("-");

            return new SimpleStringProperty("คณะ" + faculty.getName());
        });
        DepartmentNameColumn.setCellValueFactory(data -> {
            Department department = ((Staff) data.getValue()).getDepartment();

            if (department == null)
                return new SimpleStringProperty("-");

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

            if (user.isRole(UserRole.FACULTY_STAFF) || user.isRole(UserRole.DEPARTMENT_STAFF) || user.isRole(UserRole.ADVISOR))
                if (user.isRole(selectedUserRoleFilter) && user.isUsernameContains(keyword))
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

                selectedUserRoleFilter = filters.get(role);
                FilterMenuButton.setText(role);

                reloadUserList();
                setTableViewData();
            }
        };

        for (Map.Entry<String, UserRole> filter : filters.entrySet()) {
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
