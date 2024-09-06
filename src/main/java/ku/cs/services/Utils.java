package ku.cs.services;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Utils {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static String getDateTimeNow() {
        return formatter.format(LocalDateTime.now());
    }

    public static void setImageView(ImageView imageView, String path, int width, int height, int radius) {
        File file = new File(path);
        Rectangle clip = new Rectangle(width, height);

        imageView.setFitHeight(height);
        imageView.setFitWidth(width);

        clip.setArcHeight(radius);
        clip.setArcWidth(radius);

        imageView.setClip(clip);
        imageView.setImage(new Image(file.toURI().toString()));
    }
}
