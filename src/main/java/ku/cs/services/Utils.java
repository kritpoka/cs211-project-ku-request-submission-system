package ku.cs.services;

import at.favre.lib.crypto.bcrypt.BCrypt;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.enums.UserRole;
import org.apache.commons.lang3.RandomStringUtils;

import java.io.File;
import java.io.IOException;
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
        imageView.setPreserveRatio(true);
        imageView.setImage(new Image(file.toURI().toString()));
    }

    public static String getRoleLabel(UserRole userRole) {
        return switch (userRole) {
            case UserRole.STUDENT -> "นิสิต";
            case UserRole.ADVISOR -> "อาจารย์";
            case UserRole.DEPARTMENT_STAFF -> "เจ้าหน้าที่ภาควิชา";
            case UserRole.FACULTY_STAFF -> "เจ้าหน้าที่คณะ";
            case UserRole.ADMIN -> "ผู้ดูแลระบบ";
            default -> "ไม่สามารระบุได้";
        };
    }

    public static String generatePassword(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@!#$%&";

        return RandomStringUtils.random(length, characters);
    }

    public static String getApproveRoleLabel(ApproverRole role, String suffix) {
        return switch (role) {
            case DEAN -> "คณะบดี" + suffix;
            case DEPUTY_DEAN -> "รองคณะบดี" + suffix;
            case ACTING_DEAN -> "รักษาการแทนคณะบดี" + suffix;
            case DEPARTMENT_HEAD -> "หัวหน้าภาควิชา" + suffix;
            case DEPUTY_DEPARTMENT_HEAD -> "รองหัวหน้าภาควิชา" + suffix;
            case ACTING_DEPARTMENT_HEAD -> "รักษาการแทนหัวหน้าภาควิชา" + suffix;
        };
    }

    public static void goToMainPageOfRole(UserRole role) throws IOException {
        switch (role) {
            case STUDENT -> FXRouter.goTo("student/request-list");
            case ADVISOR -> FXRouter.goTo("advisor/request-approve-list");
            case FACULTY_STAFF -> FXRouter.goTo("faculty/request-list");
            case DEPARTMENT_STAFF -> FXRouter.goTo("department/request-list");
            case ADMIN -> FXRouter.goTo("admin/dashboard");
        }
    }
}
