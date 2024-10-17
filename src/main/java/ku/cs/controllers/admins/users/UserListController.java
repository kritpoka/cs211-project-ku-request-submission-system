package ku.cs.controllers.admins.users;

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
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.*;
import ku.cs.models.users.enums.UserRole;
import ku.cs.services.Credential;
import ku.cs.services.Utils;
import ku.cs.services.comparators.UserLastLoginComparator;
import ku.cs.services.filters.users.FilterUserByExceptUsername;
import ku.cs.services.filters.users.FilterUserByRole;
import ku.cs.services.filters.users.FilterUserByUsername;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class UserListController {
    @FXML TextField SearchTextField;
    @FXML MenuButton FilterMenuButton;
    @FXML TableView<User> Table;
    @FXML TableColumn<User, ImageView> ProfileImageColumn;
    @FXML TableColumn<User, String> UsernameColumn;
    @FXML TableColumn<User, String> RoleColumn;
    @FXML TableColumn<User, String> StatusColumn;
    @FXML TableColumn<User, String> LastLoginColumn;

    @FXML Label FullNameLabel;
    @FXML ImageView ProfileImage;
    @FXML ComboBox<String> SuspendComboBox;

    private final Map<String, UserRole> filters = new LinkedHashMap<>() {
        {
            put("ทั้งหมด", null);
            put("นิสิต", UserRole.STUDENT);
            put("อาจารย์", UserRole.ADVISOR);
            put("เจ้าหน้าที่ภาควิชา", UserRole.DEPARTMENT_STAFF);
            put("เจ้าหน้าที่คณะ", UserRole.FACULTY_STAFF);
            put("ผู้ดูแลระบบ", UserRole.ADMIN);
        }
    };

    private UserList userList;
    private User selectedUser;
    private UserRole selectUserRoleFilter;

    @FXML
    public void initialize() {
        userList = new UserList();

        // inits
        initComboBoxData();
        setTableViewData();
        clearSelectedUserData();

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
        LastLoginColumn.setCellValueFactory(data -> {
            User user = data.getValue();

            if (user.getLastLogin() == 0) {
                return new SimpleStringProperty("-");
            }

            return new SimpleStringProperty(Utils.getDateTimeFormatter(user.getLastLogin()));
        });
        StatusColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(!data.getValue().getStatus() ? "ถูกระงับ" : "ปกติ");
        });
        RoleColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getRoleLabel());
        });

        userList.sort(new UserLastLoginComparator());

        String keyword = SearchTextField.getText().trim();
        List<Object> users = userList.getUsers(
                new FilterUserByRole(selectUserRoleFilter),
                new FilterUserByUsername(keyword, true),
                new FilterUserByExceptUsername(Credential.getUsername())
        );

        Table.getItems().clear();
        for (Object obj : users)
            Table.getItems().add((User) obj);
    }

    private void reloadUserList() {
        userList = new UserList();
    }

    private void initComboBoxData() {
        String[] actions = {
                "ระงับ",
                "ปลดล๊อค"
        };

        SuspendComboBox.getItems().addAll(actions);
    }

    private void setSelectedUserInfo() {
        FullNameLabel.setText(selectedUser.getFullName());
        Utils.setImageView(
                ProfileImage,
                selectedUser.getProfileImage(),
                128,
                128,
                32
        );
    }

    private void clearSelectedUserData() {
        FullNameLabel.setText("โปรดเลือกผู้ใช้งาน");
        ProfileImage.setImage(null);
        SuspendComboBox.getSelectionModel().selectFirst();
    }

    private void initTableViewListener() {
        Table.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<User>() {
            @Override
            public void changed(ObservableValue<? extends User> observable, User oldValue, User newValue) {
                if (newValue == null) {
                    selectedUser = null;
                    clearSelectedUserData();
                } else {
                    selectedUser = newValue;
                    setSelectedUserInfo();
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

                selectUserRoleFilter = filters.get(role);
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
    private void onClickUpdateButton() {
        if (selectedUser == null) {
            FXAlert.showWarning("โปรดเลือกบัญชีก่อนดำเนินการอื่น ๆ");
            return;
        }

        if (!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        boolean status = !SuspendComboBox
                .getSelectionModel()
                .getSelectedItem()
                .equals("ระงับ");

        try {
            userList.updateUserStatusByUsername(
                    status,
                    selectedUser.getUsername()
            );

            reloadUserList();
            setTableViewData();
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }
}
