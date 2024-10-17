package ku.cs.controllers.about;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class AboutUsController {
    @FXML private ImageView imageProfile1;
    @FXML private ImageView imageProfile2;
    @FXML private ImageView imageProfile3;
    @FXML private ImageView imageProfile4;

    public void initialize() {
        applyRoundedClip(imageProfile1);
        applyRoundedClip(imageProfile2);
        applyRoundedClip(imageProfile3);
        applyRoundedClip(imageProfile4);
    }

    private void applyRoundedClip(ImageView imageView) {
        Rectangle clip = new Rectangle(
                imageView.getFitWidth(), imageView.getFitHeight()
        );
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        imageView.setClip(clip);
    }
}
