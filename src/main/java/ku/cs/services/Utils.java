package ku.cs.services;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import ku.cs.models.users.types.Role;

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

    public static String getRoleLabel(Role role) {
        return switch (role) {
            case Role.STUDENT -> "นิสิต";
            case Role.ADVISOR -> "อาจารย์";
            case Role.DEPARTMENT_STAFF -> "เจ้าหน้าที่ภาควิชา";
            case Role.FACULTY_STAFF -> "เจ้าหน้าที่คณะ";
            case Role.ADMIN -> "ผู้ดูแลระบบ";
            default -> "ไม่สามารระบุได้";
        };
    }
}
