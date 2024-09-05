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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class UsersManagementController {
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
        userList = new UserList();

        // inits
        initComboBoxData();
        setTableViewData(userList.getUsers());
        clearSelectedUserData();

        // listeners
        initTableViewListener();
        initTextFieldListener();
        initMenuButtonListener();
    }

    private void setTableViewData(ArrayList<Object> users) {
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

            if (user.getLastLogin().isEmpty()) {
                return new SimpleStringProperty("-");
            }

            return new SimpleStringProperty(user.getLastLogin());
        });
        StatusColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getIsBanned() ? "ถูกระงับ" : "ปกติ");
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

        Table.getItems().clear();

        for (Object obj : users)  {
            User user = (User)obj;

            if (user.isUsernameContains(SearchTextField.getText()))
                if (selectedFilter == null || selectedFilter == obj.getClass())
                    Table.getItems().add(user);
        }
    }

    private void reloadTableViewData() {
        userList = new UserList();
        setTableViewData(userList.getUsers());
    }

    private void initComboBoxData() {
        String[] actions = {
                "ระงับ",
                "ปลดล๊อค"
        };

        // clear selected cell
        SuspendComboBox.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setText(SuspendComboBox.getPromptText());
                } else {
                    setText(item);
                }
            }
        });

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
        SuspendComboBox.getSelectionModel().clearSelection();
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
                reloadTableViewData();
            }
        });
    }

    private void initMenuButtonListener() {
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String role = ((MenuItem)e.getSource()).getText();

                selectedFilter = filters.get(role);
                FilterMenuButton.setText(role);

                reloadTableViewData();
            }
        };

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            MenuItem menuItem = new MenuItem(filter.getKey());

            menuItem.setOnAction(event);
            FilterMenuButton.getItems().add(menuItem);
        }
    }

    @FXML
    private void onClickUpdateButton() {
        if (selectedUser == null)
            return;

        boolean isBanned = SuspendComboBox.getSelectionModel().isSelected(0);

        userList.setBannedUserByUsername(selectedUser.getUsername(), isBanned);
        userList.saveAll();

        reloadTableViewData();
    }
}
