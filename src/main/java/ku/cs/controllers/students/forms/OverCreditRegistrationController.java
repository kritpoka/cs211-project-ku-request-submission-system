package ku.cs.controllers.students.forms;

import com.dustinredmond.fxalert.FXAlert;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfReader;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import ku.cs.models.requests.LateRegistrationList;
import ku.cs.models.requests.OverCreditRegistrationList;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.OverCreditRegistration;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class OverCreditRegistrationController {
    @FXML private TextField FirstNameTextField;
    @FXML private TextField LastNameTextField;
    @FXML private ComboBox<Integer> AcademicLevelListComboBox;
    @FXML private TextField StudentIDTextField;
    @FXML private TextField PhoneNumberTextField;
    @FXML private TextField EmailTextField;
    @FXML private TextField ReasonTextField;
    @FXML private TextField SemesterTextField;
    @FXML private TextField AcademicYearTextField;
    @FXML private TextField FromCreditTextField;
    @FXML private TextField ToCreditTextField;

    @FXML private Label AttachFileNameLabel;
    @FXML private Label SignatureFileNameLabel;

    private UserList userList;
    private Student student;
    private OverCreditRegistrationList overCreditRegistrationList;
    private File attachFile;
    private File eSignatureFile;
    private Validator validator = new Validator();

    @FXML
    public void initialize() {
        userList = new UserList();
        overCreditRegistrationList = new OverCreditRegistrationList();
        student = (Student)userList.findByUsername(Credential.getUsername());

        setAcademicLevelListComboBox();
        setDefaultInformation();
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
        EmailTextField.setText(student.getEmail());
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
        if (!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        AcademicLevelListComboBox.getSelectionModel().selectFirst();
        PhoneNumberTextField.clear();
        EmailTextField.clear();
        ReasonTextField.clear();
        SemesterTextField.clear();
        AcademicYearTextField.clear();
        FromCreditTextField.clear();
        ToCreditTextField.clear();

        attachFile = null;
        eSignatureFile = null;
        AttachFileNameLabel.setText("โปรดเลือกไฟล์ PDF (ขนาดไม่เกิน 1 MB)");
        SignatureFileNameLabel.setText("โปรดเลือกไฟล์รูปภาพ (ขนาดไม่เกิน 1 MB)");
    }

    @FXML
    private void onClickCreateForm() {
        int academicLevel = AcademicLevelListComboBox.getSelectionModel().getSelectedItem();
        String phoneNumber = PhoneNumberTextField.getText().trim();
        String reason = ReasonTextField.getText().trim();
        String email = EmailTextField.getText().trim();
        int semester = 0;
        int academicYear = 0;
        int fromCredit = 0;
        int toCredit = 0;

        if (!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try {
            semester = Integer.parseInt(SemesterTextField.getText().trim());
            academicYear = Integer.parseInt(AcademicYearTextField.getText().trim());
            fromCredit = Integer.parseInt(FromCreditTextField.getText().trim());
            toCredit = Integer.parseInt(ToCreditTextField.getText().trim());

            if (semester < 1 || semester > 3)
                throw new IllegalArgumentException("ภาคเรียนต้องเป็น 1-3 เท่านั้น");

            if (academicYear < 1)
                throw new IllegalArgumentException("ปีการศึกษาไม่ถูกต้อง");

            if (fromCredit < 1 || toCredit < 1)
                throw new IllegalArgumentException("จำนวนหน่วยกิตไม่ถูกต้อง");

            if (attachFile == null || eSignatureFile == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์แนบให้ครบ");

            OverCreditRegistration request = overCreditRegistrationList.createRequest(
                    academicLevel,
                    phoneNumber,
                    reason,
                    email,
                    semester,
                    academicYear,
                    fromCredit,
                    toCredit,
                    student.getUsername()
            );

            // request to pdf
            PDFWriter pdf = new PDFWriter(
                    "data/requests/prototype-forms/OVER_CREDIT_REGISTRATION.pdf",
                    request.getAttachFile()
            );
            pdf.writeHeaderRequestForm(request);
            pdf.write("EMAIL", email);
            pdf.write("SEMESTER", String.valueOf(semester));
            pdf.write("ACADEMIC_YEAR", String.valueOf(academicYear));
            pdf.write("FROM_CREDIT", String.valueOf(fromCredit));
            pdf.write("TO_CREDIT", String.valueOf(toCredit));
            pdf.writeSignature("STUDENT_SIGNATURE", eSignatureFile);
            pdf.merge(new PdfDocument(new PdfReader(attachFile)));
            pdf.close();

            FXRouter.goTo("student/request-list");
        } catch (NumberFormatException e) {
            FXAlert.showWarning("จำนวนทั้งหมดทุกช่องต้องไม่ว่างและเป็นตัวเลขเท่านั้น");
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}