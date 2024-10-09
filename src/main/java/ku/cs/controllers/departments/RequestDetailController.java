package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import ku.cs.controllers.components.requests.RequestHeaderController;
import ku.cs.controllers.components.requests.RequestPdfViewerController;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.ApproverList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.interfaces.Staff;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;
import ku.cs.services.converters.ApproverRoleConverter;
import org.w3c.dom.Text;

import java.io.File;

public class RequestDetailController {
    @FXML ScrollPane scrollPane;

    @FXML private RequestHeaderController RequestHeaderController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;

    @FXML private Label AdvisorNameLabel;
    @FXML private ImageView AdvisorProfileImage;

    @FXML private ComboBox<String> ApproverComboBox;

    @FXML private Label AttachFileNameLabel;

    @FXML private TextArea Reasson;

    private RequestList requestList;
    private Request request;

    private File attachFile;

    private Staff user;
    private UserList userList;
    private ApproverList approverList;

    @FXML
    public void initialize() {
        requestList = new RequestList();
        request = (Request) requestList.findRequestById((String)FXRouter.getData());

        userList = new UserList();
        user = (Staff) userList.findByUsername(Credential.getUsername());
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
        String approver = ApproverComboBox.getSelectionModel().getSelectedItem();

        if(approver.equals("ไม่ระบุ")){
            FXAlert.showWarning("โปรดเลือกผู้อนุัติก่อนก่อนดำเนินการ");
            return;
        }

        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if(!isConfirm) return;
    }

    @FXML
    private void onClickReject() throws Exception{
        String reason = Reasson.getText();

        if(reason.equals("")){
            FXAlert.showWarning("โปรดกรอกเหตผลก่อนดำเนินการ");
            return;
        }

        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if(!isConfirm) return;

        request
    }

    @FXML
    private void onClickUploadFile() throws Exception{
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File(System.getProperty("user.dir")));
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("select pdf", "*.pdf"));

        attachFile = fileChooser.showOpenDialog(null);

        if(attachFile == null)
            return;

        double fileSizeInMB = (attachFile.length() / 1024) / 1024;

        if(fileSizeInMB > 1.0){
            FXAlert.showWarning("ขนาดไฟล์เกิน 1 MB");
            return;
        }

        AttachFileNameLabel.setText(String.format("%s (%.1f MB)", attachFile.getName(), fileSizeInMB));
    }

    private void setApproverComboBox(){
        ApproverComboBox.getItems().clear();
        ApproverComboBox.getItems().add("ไม่ระบุ");

        for(Approver approver : approverList.getApprovers()){
            ApproverComboBox.getItems().add(approver.getFullName());
        }

        ApproverComboBox.getSelectionModel().selectFirst();
    }
}
