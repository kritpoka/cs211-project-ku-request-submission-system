package ku.cs.controllers.accounts;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.User;
import ku.cs.services.Credential;
import ku.cs.services.Utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class UploadUserProfileController {
    @FXML ImageView UserProfileImage;

    UserList userList;
    User user;

    @FXML
    private void initialize() {
        userList = new UserList();
        user = (User) userList.findByUsername(Credential.getUsername());

        Utils.setImageView(UserProfileImage,
                user.getProfileImage(),
                110,
                110,
                120
        );
    }

    @FXML
    private void onClickUploadFile() {
        FileChooser chooser = new FileChooser();
        chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("select image", "*.png", "*.jpg", "*.jpeg"));

        File file = chooser.showOpenDialog(null);

        if (file == null)
            return;

        long fileSizeInMB = (file.length() / 1024) / 1024;

        if (fileSizeInMB > 1) {
            FXAlert.showWarning("ไฟล์รูปภาพเกิน 1 MB");
            return;
        }

        try {
            File destDir = new File("data/users/images");

            if (!destDir.exists())
                destDir.mkdirs();

            String[] fileSplit = file.getName().split("\\.");
            String filename = user.getUsername() + "." + fileSplit[fileSplit.length - 1];
            Path target = FileSystems.getDefault().getPath(
                    destDir.getAbsolutePath() + System.getProperty("file.separator") + filename
            );
            String filePath = destDir + "/" + filename;

            Files.copy(file.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
            Utils.setImageView(UserProfileImage,
                    filePath,
                    110,
                    110,
                    120
            );

            user.setProfileImage(filePath);
            userList.saveAll();
        } catch (IOException e) {
            FXAlert.showException(e, "เกิดข้อผิดพลาดเกี่ยวกับเปิดไฟล์", "");
        }
    }
}
