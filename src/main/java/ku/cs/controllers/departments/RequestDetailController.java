package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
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
import java.text.SimpleDateFormat;
import java.util.Date;

public class RequestDetailController {
    @FXML ScrollPane scrollPane;

    @FXML private RequestHeaderController RequestHeaderController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;

    @FXML private Label AdvisorNameLabel;
    @FXML private ImageView AdvisorProfileImage;

    @FXML private ComboBox<Approver> ApproverComboBox;

    @FXML private Label AttachFileNameLabel;

    @FXML private TextArea Reason;

    private RequestList requestList;
    private Request request;

    private File eSignatureFile;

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

            if(eSignatureFile == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ลายเซ็นต์");

            requestList.acceptRequest(
                    request.getId(),
                    RequestStatus.DEPARTMENT_HEAD_ACCEPT,
                    RequestStatusDetail.PENDING_TO_DEAN,
                    approver.getFirstName(),
                    approver.getLastName(),
                    RequestApprovalLevel.DEPARTMENT
            );
            writeFile(true, approver);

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

            if (eSignatureFile == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์ลายเซ็นต์");

            requestList.rejectRequest(
                    request.getId(),
                    RequestStatus.DEPARTMENT_HEAD_REJECTED,
                    Reason.getText(),
                    approver.getFullName(),
                    approver.getLastName(),
                    RequestApprovalLevel.DEPARTMENT
            );
            writeFile(false, approver);

            FXRouter.goTo("department/request-list");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }

    }

    private void writeFile(boolean accept, Approver approver) {
        Date date = new Date(request.getUpdatedAt());

        PDFWriter pdf = new PDFWriter(
                request.getAttachFile(),
                request.getAttachFile()
        );

        if (accept)
            pdf.write("HEAD_DEPARTMENT_ACCEPT", "Yes");
        else
            pdf.write("HEAD_DEPARTMENT_REJECT", "Yes");

        pdf.write("HEAD_DEPARTMENT_NAME", approver.getFullName());
        pdf.write("HEAD_DEPARTMENT_DAY", new SimpleDateFormat("dd").format(date));
        pdf.write("HEAD_DEPARTMENT_MONTH", new SimpleDateFormat("MM").format(date));
        pdf.write("HEAD_DEPARTMENT_YEAR", new SimpleDateFormat("yyyy").format(date));
        pdf.writeSignature("HEAD_DEPARTMENT_SIGNATURE", eSignatureFile);
        pdf.close();
    }

    @FXML
    private void onClickUploadFile() throws Exception{
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File(System.getProperty("user.dir")));
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("select images", "*.png", "*.jpg", "*.jpeg"));

        eSignatureFile = fileChooser.showOpenDialog(null);

        if(eSignatureFile == null)
            return;

        double fileSizeInMB = (eSignatureFile.length() / 1024) / 1024;

        if(fileSizeInMB > 1.0){
            FXAlert.showWarning("ขนาดไฟล์เกิน 1 MB");
            return;
        }

        AttachFileNameLabel.setText(String.format("%s (%.1f MB)", eSignatureFile.getName(), fileSizeInMB));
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
