package ku.cs.controllers.students.forms;

import com.dustinredmond.fxalert.FXAlert;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfReader;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import ku.cs.models.requests.LateRegistrationList;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.LateRegistration;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Credential;
import ku.cs.services.FXRouter;
import ku.cs.services.PDFWriter;
import ku.cs.services.Utils;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class LateRegistrationController {
    @FXML private ComboBox<String> PrefixListComboBox;
    @FXML private TextField FirstNameTextField;
    @FXML private TextField LastNameTextField;
    @FXML private ComboBox<Integer> AcademicLevelListComboBox;
    @FXML private TextField StudentIDTextField;
    @FXML private TextField PhoneNumberTextField;
    @FXML private TextField EmailTextField;
    @FXML private TextArea ReasonTextArea;

    @FXML private Label AttachFileNameLabel;
    @FXML private Label SignatureFileNameLabel;

    UserList userList;
    Student student;
    LateRegistrationList lateRegistrationList;

    File attachFile;
    File eSignatureFile;

    @FXML
    public void initialize() {
        userList = new UserList();
        lateRegistrationList = new LateRegistrationList();
        student = (Student)userList.findByUsername(Credential.getUsername());

        setPrefixListComboBox();
        setAcademicLevelListComboBox();
        setDefaultInformation();
    }

    private void setPrefixListComboBox() {
        String[] sex = { "นาย", "นาง", "นางสาว" };

        PrefixListComboBox.getItems().addAll(sex);
        PrefixListComboBox.getSelectionModel().selectFirst();
    }

    private void setAcademicLevelListComboBox() {
        for (int level = 1; level <= 4; ++level)
            AcademicLevelListComboBox.getItems().add(level);

        AcademicLevelListComboBox.getSelectionModel().selectFirst();
    }

    private void setDefaultInformation() {
        FirstNameTextField.setText(student.getFirstName());
        LastNameTextField.setText(student.getLastName());
        StudentIDTextField.setText(student.getStudentId());
    }

    @FXML
    private void onClickUploadAttachFile() {
        FileChooser chooser = new FileChooser();
        chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("select pdf", "*.pdf"));

        attachFile = chooser.showOpenDialog(null);

        if (attachFile == null)
            return;

        double fileSizeInMB = (attachFile.length() / 1024) / 1024;

        if (fileSizeInMB > 1.0) {
            FXAlert.showWarning("ขนาดไฟล์เกิน 1 MB");
            return;
        }

        AttachFileNameLabel.setText(String.format("%s (%.1f MB)", attachFile.getName(), fileSizeInMB));
    }

    @FXML
    private void onClickUploadSignatureFile() {
        FileChooser chooser = new FileChooser();
        chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("select images", "*.png", "*.jpg", "*.jpeg"));

        eSignatureFile = chooser.showOpenDialog(null);

        if (eSignatureFile == null)
            return;

        double fileSizeInMB = (eSignatureFile.length() / 1024) / 1024;

        if (fileSizeInMB > 1.0) {
            FXAlert.showWarning("ขนาดไฟล์เกิน 1 MB");
            return;
        }

        SignatureFileNameLabel.setText(String.format("%s (%.1f MB)", eSignatureFile.getName(), fileSizeInMB));
    }

    @FXML
    private void onClickClearForm() {
        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if (!isConfirm)
            return;

        PrefixListComboBox.getSelectionModel().selectFirst();
        AcademicLevelListComboBox.getSelectionModel().selectFirst();
        PhoneNumberTextField.clear();
        EmailTextField.clear();
        ReasonTextArea.clear();
    }

    @FXML
    private void onClickCreateForm() {
        String sex = PrefixListComboBox.getSelectionModel().getSelectedItem();
        Integer academicLevel = AcademicLevelListComboBox.getSelectionModel().getSelectedItem();
        String phoneNumber = PhoneNumberTextField.getText().trim();
        String email = EmailTextField.getText().trim();
        String reason = ReasonTextArea.getText().trim();

        // replace newline to text
        reason = reason.replaceAll("\n", "\\\\n");

        if (sex.isEmpty() || academicLevel == 0 || phoneNumber.isEmpty() || email.isEmpty() ||
                attachFile == null || eSignatureFile == null || reason.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if (!isConfirm)
            return;

        String requestId = UUID.randomUUID().toString();
        Long timestamp = Utils.getTimestampNow();

        String sourcePath = "data/requests/prototype-forms/LATE_REGISTRATION.pdf";
        String destPath = "data/requests/attach-files/" + requestId + ".pdf";

        try {
            LateRegistration request =  new LateRegistration(
                    requestId,
                    RequestStatus.NEW_REQUEST,
                    RequestStatusDetail.PENDING_TO_ADVISOR,
                    null,
                    student,
                    academicLevel,
                    email,
                    phoneNumber,
                    reason,
                    student.getAdvisor(),
                    null,
                    destPath,
                    timestamp,
                    timestamp
            );

            lateRegistrationList.add(request);
            lateRegistrationList.save();

            // request to pdf
            PDFWriter pdf = new PDFWriter(sourcePath, destPath);
            pdf.writeHeaderRequestForm(request);
            pdf.writeESignature("STUDENT_SIGNATURE", eSignatureFile);
            pdf.merge(new PdfDocument(new PdfReader(attachFile)));
            pdf.close();

            FXRouter.goTo("student/request-list");
        } catch (IOException e) {
            FXAlert.showException(e, "เกิดข้อผิดพลาดเกี่ยวกับการอัพโหลดไฟล์", "");
        }
    }
}
