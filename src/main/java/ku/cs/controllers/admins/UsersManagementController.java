package ku.cs.controllers.admins;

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
import ku.cs.services.Utils;

import java.util.HashMap;
import java.util.Map;

public class UsersManagementController {
    @FXML ComboBox ComboBox;

    @FXML TextField SearchTextField;
    @FXML MenuButton FilterButton;
    @FXML TableView<User> TableView;
    @FXML TableColumn<User, ImageView> ProfileImageColumn;
    @FXML TableColumn<User, String> UsernameColumn;
    @FXML TableColumn<User, String> RoleColumn;
    @FXML TableColumn<User, String> StatusColumn;
    @FXML TableColumn<User, String> LastLoginColumn;

    @FXML Label fullNameLabel;
    @FXML ImageView profileImage;

    private final Map<String, Object> filters = new HashMap<>() {
        {
            put("ทั้งหมด", null);
            put("นิสิต", Student.class);
            put("อาจารย์", Advisor.class);
            put("เจ้าหน้าที่ภาควิชา", DepartmentStaff.class);
            put("เจ้าหน้าที่คณะ", FacultyStaff.class);
            put("ผู้ดูแลระบบ", Admin.class);
        }
    };

    private UserList userList;
    private User selectedUser;
    private Object selectedFilter;

    @FXML
    public void initialize() {
        setupComboBox();
        setupTableView();
        clearSelectedUserInfo();

        // listeners
        setupSelectedUserListener();
        setupSearchTextFieldListener();
        setupFilterRoleButtonListener();
    }

    private void setupComboBox() {
        String[] actions = {
                "ระงับ",
                "ปลดล๊อค"
        };

        ComboBox.getItems().addAll(actions);
        ComboBox.getSelectionModel().selectFirst();
    }

    private void setupTableView() {
        userList = new UserList();

        ProfileImageColumn.setCellValueFactory(data -> {
            User user = data.getValue();

            ImageView imageView = new ImageView();
            Utils.setImageView(imageView, user.getProfileImage(), 24, 24, 10);

            return new SimpleObjectProperty<>(imageView);
        });
        UsernameColumn.setCellValueFactory(new PropertyValueFactory<User, String>("username"));
        LastLoginColumn.setCellValueFactory(data -> {
            User user = data.getValue();

            if (user.getLastLogin().isEmpty()) {
                return new SimpleStringProperty("-");
            }

            return new SimpleStringProperty(user.getLastLogin());
        });
        StatusColumn.setCellValueFactory(data -> {
            User user = data.getValue();

            return new SimpleStringProperty(user.getIsBanned() ? "ถูกระงับ" : "ปกติ");
        });
        RoleColumn.setCellValueFactory(data -> {
            switch (data.getValue()) {
                case Student ignore:
                    return new SimpleStringProperty("นิสิต");

                case Advisor ignore:
                    return new SimpleStringProperty("อาจารย์");

                case DepartmentStaff ignore:
                    return new SimpleStringProperty("เจ้าหน้าที่ภาควิชา");

                case FacultyStaff ignore:
                    return new SimpleStringProperty("เจ้าหน้าที่คณะ");

                case Admin ignore:
                    return new SimpleStringProperty("ผู้ดูแลระบบ");

                default:
                    return new SimpleStringProperty("ไม่สามารระบุได้");
            }
        });

        TableView.getItems().clear();

        for (Object obj : userList.getUsers())  {
            User user = (User)obj;

            if (user.getUsername().contains(SearchTextField.getText()))
                if (selectedFilter == null || selectedFilter == obj.getClass())
                    TableView.getItems().add(user);
        }
    }

    private void setSelectedUserInfo() {
        // FullName
        fullNameLabel.setText(selectedUser.getFullName());

        // Profile Image
        Utils.setImageView(profileImage, selectedUser.getProfileImage(), 128, 128, 32);
    }

    private void clearSelectedUserInfo() {
        fullNameLabel.setText("โปรดเลือกผู้ใช้งาน");
        profileImage.setImage(null);
    }

    private void setupSelectedUserListener() {
        TableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<User>() {
            @Override
            public void changed(ObservableValue<? extends User> observable, User oldValue, User newValue) {
                if (newValue == null) {
                    selectedUser = null;
                    clearSelectedUserInfo();
                } else {
                    selectedUser = newValue;
                    setSelectedUserInfo();
                }
            }
        });
    }

    private void setupSearchTextFieldListener() {
        SearchTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                setupTableView();
            }
        });
    }

    private void setupFilterRoleButtonListener() {
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String role = ((MenuItem)e.getSource()).getText();

                selectedFilter = filters.get(role);
                FilterButton.setText(role);

                setupTableView();
            }
        };

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            MenuItem menuItem = new MenuItem(filter.getKey());

            menuItem.setOnAction(event);
            FilterButton.getItems().add(menuItem);
        }
    }

    @FXML
    private void onClickUpdateButton() {
        if (selectedUser == null)
            return;

        boolean isBanned = ComboBox.getSelectionModel().isSelected(0);

        userList.setBannedUserByUsername(selectedUser.getUsername(), isBanned);
        userList.saveAll();

        setupTableView();
    }
}
