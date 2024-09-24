package ku.cs.services;

import at.favre.lib.crypto.bcrypt.BCrypt;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import ku.cs.models.users.types.Role;
import org.apache.commons.lang3.RandomStringUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Utils {
    public static String hashPassword(String password) {
        return BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    public static Long getTimestampNow() {
        return System.currentTimeMillis();
    }

    public static String getDateTimeFormatter(long timestamp) {
        return new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date(timestamp));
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

    public static String generatePassword(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@!#$%&";

        return RandomStringUtils.random(length, characters);
    }

    public static <T extends ComboBox> void onPromptTextListener(T Component) {
        Component.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (item == null || empty) {
                    setText(Component.getPromptText());
                } else {
                    setText(item);
                }
            }
        });
    }
}
