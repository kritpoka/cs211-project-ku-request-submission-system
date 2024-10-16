package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import ku.cs.controllers.components.requests.*;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.enums.*;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.FXRouter;
import ku.cs.services.converters.ApproverConverter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class RequestDetailController {
    @FXML private RequestHeaderController RequestHeaderController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;
    @FXML private RequestFormDetailController RequestFormDetailController;
    @FXML private RequestApprovalHistoryController RequestApprovalHistoryController;
    @FXML private ComboBox<Approver> ApproverComboBox;
    @FXML private Label AttachFileNameLabel;
    @FXML private TextField Reason;

    private RequestList requestList;
    private Request request;
    private File file;
    private ApproverList approverList;

    @FXML
    public void initialize() {
        requestList = new RequestList();
        request = (Request) requestList.findById((String) FXRouter.getData());
        approverList = new ApproverList();
        RequestHeaderController.init(request);
        RequestPdfViewerController.init(new File(request.getAttachFile()));
        RequestFormDetailController.init(request);
        RequestApprovalHistoryController.init(request.getApprovalHistories());
        setApproverComboBox();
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
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ที่ลงนามแล้ว");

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

    private void setApproverComboBox(){
        ApproverComboBox.getItems().clear();
        ApproverComboBox.setConverter(new ApproverConverter());

        for(Approver approver : approverList.getApprovers()){
            ApproverComboBox.getItems().add(approver);
        }

        ApproverComboBox.getSelectionModel().selectFirst();
    }
}
