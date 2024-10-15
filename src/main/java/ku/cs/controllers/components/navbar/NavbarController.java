package ku.cs.controllers.components.navbar;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import ku.cs.models.users.*;
import ku.cs.models.users.roles.*;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;

import java.io.File;
import java.io.IOException;

public class NavbarController {
    @FXML private AnchorPane navbarAnchorPane;
    @FXML private ImageView userProfileImage;
    @FXML private Label nameLabel;
    @FXML private Label roleLabel;
    @FXML private Pane menuItemPane;
    @FXML private BorderPane accountSettingMenu;

    Object user;

    public void initialize() throws IOException {
        user = new UserList().findByUsername(Credential.getUsername());

        setAccountInfo();
        setMenuList();
        setNavbarActive();
    }

    @FXML
    private void onClickAccountSetting() throws IOException {
        FXRouter.goTo("account-setting");
    }

    @FXML
    private void onClickLogout() throws IOException {
        Credential.clear();
        FXRouter.goTo("login");
    }

    @FXML
    private void onClickAbout() throws IOException {
        FXRouter.goTo("about");
    }

    private void setAccountInfo() {
        setProfileImage();
        nameLabel.setText(((User)user).getFullName());

        switch (user) {
            case Student ignore:
                roleLabel.setText("นิสิต");
                break;

            case Advisor ignore:
                roleLabel.setText("อาจารย์");
                break;

            case DepartmentStaff ignore:
                roleLabel.setText("เจ้าหน้าที่ภาควิชา");
                break;

            case FacultyStaff ignore:
                roleLabel.setText("เจ้าหน้าที่คณะ");
                break;

            case Admin ignore:
                roleLabel.setText("ผู้ดูแลระบบ");
                break;

            default:
                throw new RuntimeException("Not found the role");
        }
    }

    private void setProfileImage() {
        File file = new File(((User)user).getProfileImage());
        Image image = new Image(file.toURI().toString());
        Rectangle clip = new Rectangle(userProfileImage.getFitHeight(), userProfileImage.getFitWidth());

        clip.setArcHeight(50);
        clip.setArcWidth(50);

        userProfileImage.setClip(clip);
        userProfileImage.setImage(image);
    }

    private void setMenuList() throws IOException {
        String path = "/ku/cs/components/navbar/menu-list/";

        switch (user) {
            case Student ignore:
                path += "student.fxml";
                break;

            case Advisor ignore:
                path += "advisor.fxml";
                break;

            case DepartmentStaff ignore:
                path += "department-staff.fxml";
                break;

            case FacultyStaff ignore:
                path += "faculty-staff.fxml";
                break;

            case Admin ignore:
                path += "admin.fxml";
                break;

            default:
                throw new RuntimeException("Not found the role");
        }

        menuItemPane.getChildren().add(
                FXMLLoader.load(getClass().getResource(path))
        );
    }

    private void setNavbarActive() {
        String routeLabel = FXRouter.getCurrentRouteLabel();

        if (routeLabel.equals("account-setting")) {
            accountSettingMenu.getStyleClass().add("active");
        } else {
            Node navbarItem = menuItemPane.lookup("#" + routeLabel);

            if (navbarItem == null)
                return;

            navbarItem.getStyleClass().add("active");
        }
    }
}