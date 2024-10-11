package ku.cs.services;

import at.favre.lib.crypto.bcrypt.BCrypt;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import ku.cs.models.requests.enums.RequestApprovalLevel;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.enums.RequestType;
import ku.cs.models.requests.types.LateRegistration;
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

    public static String getApprovalLevelLabel(RequestApprovalLevel level) {
        return switch (level) {
            case ADVISOR -> "ระดับอาจารย์";
            case DEPARTMENT -> "ระดับหัวหน้าภาควิชา";
            case FACULTY -> "ระดับคณบดี";
        };
    }

    public static void goToMainPageOfRole(UserRole role) throws IOException {
        switch (role) {
            case STUDENT -> FXRouter.goTo("student/request-list");
            case ADVISOR -> FXRouter.goTo("advisor/request-list");
            case FACULTY_STAFF -> FXRouter.goTo("faculty/request-list");
            case DEPARTMENT_STAFF -> FXRouter.goTo("department/request-list");
            case ADMIN -> FXRouter.goTo("admin/dashboard");
        }
    }

    public static String getRequestStatusLabel(RequestStatus status) {
        return switch (status) {
            case NEW_REQUEST -> "ใบคำร้องใหม่";
            case ADVISOR_ACCEPTED -> "อนุมัติโดยอาจารย์ที่ปรึกษา";
            case ADVISOR_REJECTED -> "ปฏิเสธโดยอาจารย์ที่ปรึกษา";
            case DEPARTMENT_HEAD_ACCEPT -> "อนุมัติโดยหัวหน้าภาควิชา";
            case DEPARTMENT_HEAD_REJECTED -> "ปฏิเสธโดยหัวหน้าภาควิชา";
            case DEAN_ACCEPTED -> "อนุมัติโดยคณบดี";
            case DEAN_REJECTED -> "ปฏิเสธโดยคณบดี";
        };
    }

    public static String getRequestStatusDetailLabel(RequestStatusDetail statusDetail) {
        return switch (statusDetail) {
            case PENDING_TO_ADVISOR -> "คำร้องส่งต่อให้อาจารย์ที่ปรึกษา";
            case PENDING_TO_DEPARTMENT_HEAD -> "คำร้องส่งต่อให้หัวหน้าภาควิชา";
            case PENDING_TO_DEAN -> "คำร้องส่งต่อให้คณบดี";
            case DONE -> "คำร้องดำเนินการครบถ้วน";
            case REJECTED -> "คำร้องถูกปฏิเสธ";
        };
    }

    public static String getRequestTypeLabel(RequestType type) {
        return switch (type) {
            case LATE_REGISTRATION -> "ลงทะเบียนเรียนล่าช้า";
            case LEAVE_OF_ABSENCE -> "ขอลาพักการศึกษา";
            case OVER_CREDIT_REGISTRATION -> "ลงทะเบียนเกินหน่วยกิต";
        };
    }
}
