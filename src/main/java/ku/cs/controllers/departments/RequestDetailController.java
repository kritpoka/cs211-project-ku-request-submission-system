package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import ku.cs.controllers.components.requests.RequestApprovalHistoryController;
import ku.cs.controllers.components.requests.RequestFormDetailController;
import ku.cs.controllers.components.requests.RequestHeaderController;
import ku.cs.controllers.components.requests.RequestPdfViewerController;
import ku.cs.models.requests.RequestList;

import ku.cs.models.requests.enums.RequestApprovalLevel;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.*;
import ku.cs.services.converters.ApproverConverter;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RequestDetailController {
    @FXML ScrollPane scrollPane;

    @FXML private RequestHeaderController RequestHeaderController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;
    @FXML private RequestFormDetailController RequestFormDetailController;
    @FXML private RequestApprovalHistoryController RequestApprovalHistoryController;

    @FXML private Label AdvisorNameLabel;
    @FXML private ImageView AdvisorProfileImage;

    @FXML private ComboBox<Approver> ApproverComboBox;

    @FXML private Label AttachFileNameLabel;

    @FXML private TextArea Reason;

    private RequestList requestList;
    private Request request;

    private File file;

    private Personnel user;
    private UserList userList;
    private ApproverList approverList;

    @FXML
    public void initialize() {
        requestList = new RequestList();
        request = (Request) requestList.findById((String)FXRouter.getData());

        userList = new UserList();
        user = (Personnel) userList.findByUsername(Credential.getUsername());
        approverList = new ApproverList();

        RequestHeaderController.init(request);
        RequestPdfViewerController.init(new File(request.getAttachFile()));
        RequestFormDetailController.init(request);
        RequestApprovalHistoryController.init(request.getApprovalHistories());

        setAdvisor();
        setApproverComboBox();
    }

    private void setAdvisor(){
        AdvisorNameLabel.setText(request.getAdvisor().getFullName());

        Utils.setImageView(AdvisorProfileImage,
                request.getAdvisor().getProfileImage(),
                50,
                50,
                10
        );
    }

    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("department/request-list");
    }

    @FXML
    private void onClickApprove() throws Exception{
        Approver approver = ApproverComboBox.getSelectionModel().getSelectedItem();

        if(!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try{
            if (approver == null)
                throw new IllegalArgumentException("กรุณาเลือกผู้อนุมัติ");

            if(file == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ลายเซ็นต์");

            requestList.acceptRequest(
                    request.getId(),
                    RequestStatus.DEPARTMENT_HEAD_ACCEPT,
                    RequestStatusDetail.PENDING_TO_DEAN,
                    approver.getFirstName(),
                    approver.getLastName(),
                    RequestApprovalLevel.DEPARTMENT
            );
            updateFile();

            FXRouter.goTo("department/request-list");
        }catch (IllegalArgumentException e){
            FXAlert.showWarning(e.getMessage());
        }
    }

    @FXML
    private void onClickReject() throws Exception{
        Approver approver = ApproverComboBox.getSelectionModel().getSelectedItem();

        if(!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try {
            if (approver == null)
                throw new IllegalArgumentException("กรุณาเลือกผู้อนุมัติ");

            if (file == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ลายเซ็นต์");

            requestList.rejectRequest(
                    request.getId(),
                    RequestStatus.DEPARTMENT_HEAD_REJECTED,
                    Reason.getText(),
                    approver.getFirstName(),
                    approver.getLastName(),
                    RequestApprovalLevel.DEPARTMENT
            );
            updateFile();

            FXRouter.goTo("department/request-list");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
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

    private void updateFile() {
        try {
            Files.copy(file.toPath(),
                    new File(request.getAttachFile()).toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    private void setApproverComboBox(){
        ApproverComboBox.getItems().clear();
        ApproverComboBox.setConverter(new ApproverConverter());

        for(Approver approver : approverList.getApprovers()){
            ApproverComboBox.getItems().add(approver);
        }

        ApproverComboBox.getSelectionModel().selectFirst();
    }
}
