package ku.cs.controllers.advisors;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import ku.cs.controllers.components.requests.*;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.enums.RequestApprovalLevel;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.User;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class RequestDetailController {
    @FXML private RequestHeaderController RequestHeaderController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;
    @FXML private RequestFormDetailController RequestFormDetailController;
    @FXML private RequestApprovalHistoryController RequestApprovalHistoryController;


    @FXML private Label AttachFileNameLabel;
    @FXML private TextField ReasonTextField;

    private RequestList requestList;
    private Request request;
    private UserList userList;
    private User user;

    private File file;

    @FXML
    public void initialize() {
        requestList = new RequestList();
        userList = new UserList();

        request = (Request) requestList.findById((String)FXRouter.getData());
        user = (User) userList.findByUsername(Credential.getUsername());

        RequestHeaderController.init(request);
        RequestPdfViewerController.init(new File(request.getAttachFile()));
        RequestFormDetailController.init(request);
        RequestApprovalHistoryController.init(request.getApprovalHistories());
    }

    @FXML
    private void onClickUploadFile() throws Exception{
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File(System.getProperty("user.dir")));
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("select pdf", "*.pdf"));

        file = fileChooser.showOpenDialog(null);

        if(file == null)
            return;

        double fileSizeInMB = (file.length() / 1024) / 1024;

        if(fileSizeInMB > 1.0){
            FXAlert.showWarning("ขนาดไฟล์เกิน 1 MB");
            return;
        }

        AttachFileNameLabel.setText(String.format("%s (%.1f MB)", file.getName(), fileSizeInMB));
    }

    @FXML
    private void onClickApprove() throws Exception{
        if(!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try{
            if(file == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ลายเซ็นต์");

            requestList.acceptRequest(
                    request.getId(),
                    RequestStatus.ADVISOR_ACCEPTED,
                    RequestStatusDetail.PENDING_TO_DEPARTMENT_HEAD,
                    user.getFirstName(),
                    user.getLastName(),
                    RequestApprovalLevel.ADVISOR
            );
            updateFile();

            FXRouter.goTo("advisor/request-list");
        }catch (IllegalArgumentException e){
            FXAlert.showWarning(e.getMessage());
        }
    }

    @FXML
    private void onClickReject() throws Exception {
        String reason = ReasonTextField.getText().trim();

        if(!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try {
            if (file == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ลายเซ็นต์");

            requestList.rejectRequest(
                    request.getId(),
                    RequestStatus.ADVISOR_REJECTED,
                    reason,
                    user.getFirstName(),
                    user.getLastName(),
                    RequestApprovalLevel.ADVISOR
            );
            updateFile();

            FXRouter.goTo("advisor/request-list");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }

    private void updateFile() {
        try {
            File target = new File(request.getAttachFile());
            Files.copy(file.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void onClickBack() throws IOException {
        FXRouter.goTo("advisor/request-list");
    }
}
