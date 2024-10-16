package ku.cs.controllers.faculties;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import ku.cs.controllers.components.requests.RequestApprovalHistoryController;
import ku.cs.controllers.components.requests.RequestFormDetailController;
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
import ku.cs.models.users.roles.User;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.converters.ApproverConverter;
import ku.cs.services.filters.users.FilterApproverByFullName;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class RequestDetailController {
    @FXML private ku.cs.controllers.components.requests.RequestHeaderController RequestHeaderController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;
    @FXML private RequestFormDetailController RequestDetailController;
    @FXML private RequestApprovalHistoryController RequestApprovalHistoryController;
    @FXML private ComboBox<Approver> ApproverListComboBox;
    @FXML private TextField ReasonTextField;
    @FXML private Label AttachFileNameLabel;

    private RequestList requestList;
    private Request request;
    private ApproverList approverList;
    private UserList userList;
    private Personnel user;
    private File file;

    @FXML
    public void initialize() {
        requestList = new RequestList();
        approverList = new ApproverList();
        userList = new UserList();
        request = (Request) requestList.findById((String) FXRouter.getData());
        user = (Personnel) userList.findByUsername(Credential.getUsername());

        RequestHeaderController.init(request);
        RequestPdfViewerController.init(new File(request.getAttachFile()));
        RequestDetailController.init(request);
        RequestApprovalHistoryController.init(request.getApprovalHistories());

        setApproverListComboBox();
    }

    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("department/request-list");
    }

    private void setApproverListComboBox(){
        ApproverListComboBox.setConverter(new ApproverConverter());
        ApproverListComboBox.getItems().clear();

        List<Approver> approvers = approverList.getApproversByFaculty(
                user.getFaculty()
        );
        for(Approver approver : approvers)
            ApproverListComboBox.getItems().add(approver);

        ApproverListComboBox.getSelectionModel().selectFirst();
    }


    @FXML
    private void onClickUploadFile(){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File(System.getProperty("user.dir")));
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("select pdf", "*.pdf"));

        file = fileChooser.showOpenDialog(null);

        if(file == null)
            return;

        double fileSizeInMB = (double)(file.length() / 1024) / 1024;

        if(fileSizeInMB > 5.0){
            FXAlert.showWarning("ขนาดไฟล์เกิน 5 MB");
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

    @FXML
    private void onClickAccept() throws Exception{
        Approver approver = ApproverListComboBox.getSelectionModel().getSelectedItem();

        if(!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try{
            if (approver == null)
                throw new IllegalArgumentException("กรุณาเลือกผู้อนุมัติ");

            if(file == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ที่ลงนามแล้ว");

            requestList.acceptRequest(
                    request.getId(),
                    RequestStatus.DEAN_ACCEPTED,
                    RequestStatusDetail.DONE,
                    approver.getFirstName(),
                    approver.getLastName(),
                    RequestApprovalLevel.FACULTY
            );
            updateFile();

            FXRouter.goTo("faculty/request-list");
        }catch (IllegalArgumentException e){
            FXAlert.showWarning(e.getMessage());
        }
    }

    @FXML
    private void onClickReject() throws Exception{
        Approver approver = ApproverListComboBox.getSelectionModel().getSelectedItem();

        if(!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try {
            if (approver == null)
                throw new IllegalArgumentException("กรุณาเลือกผู้อนุมัติ");

            if (file == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ที่ลงนามแล้ว");

            requestList.rejectRequest(
                    request.getId(),
                    RequestStatus.DEAN_REJECTED,
                    ReasonTextField.getText(),
                    approver.getFirstName(),
                    approver.getLastName(),
                    RequestApprovalLevel.FACULTY
            );
            updateFile();

            FXRouter.goTo("faculty/request-list");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
    }
}
