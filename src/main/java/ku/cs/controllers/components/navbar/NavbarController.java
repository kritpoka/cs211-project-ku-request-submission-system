package ku.cs.controllers.components.navbar;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class NavbarController {
    @FXML
    private ImageView userProfileImage;

    @FXML private Label nameLabel;
    @FXML private Label roleLabel;

    @FXML private Pane menuItemPane;

    public void initialize() throws IOException {
        setAccountInfo();
        setMenuList();
    }

    @FXML
    private void onClickAccountSetting() throws IOException {
        FXRouter.goTo("account-setting");
    }

    @FXML
    private void onClickLogout() throws IOException {
        FXRouter.goTo("login");
    }

    private void setAccountInfo() {
        setProfileImage();
        nameLabel.setText("Krit Poka");
        roleLabel.setText("นิสิต");
    }

    private void setProfileImage() {
        // todos
        Image image = new Image(getClass().getResourceAsStream("/images/default-profile.png"));
        Rectangle clip = new Rectangle(userProfileImage.getFitHeight(), userProfileImage.getFitWidth());

        // border-radius
        clip.setArcHeight(50);
        clip.setArcWidth(50);

        userProfileImage.setClip(clip);
        userProfileImage.setImage(image);
    }

    private void setMenuList() throws IOException {
        Pane studentListPane = FXMLLoader.load(getClass().getResource("/ku/cs/components/navbar/menu-list/student.fxml"));

        menuItemPane.getChildren().add(studentListPane);
    }
}