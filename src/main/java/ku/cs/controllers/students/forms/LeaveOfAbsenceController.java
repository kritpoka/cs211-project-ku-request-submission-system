package ku.cs.controllers.students.forms;

import com.dustinredmond.fxalert.FXAlert;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfReader;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import ku.cs.models.requests.LeaveOfAbsenceList;
import ku.cs.models.requests.courses.Course;
import ku.cs.models.requests.courses.CourseList;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.LeaveOfAbsence;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class LeaveOfAbsenceController {
    @FXML private TextField FirstNameTextField;
    @FXML private TextField LastNameTextField;
    @FXML private ComboBox<Integer> AcademicLevelListComboBox;
    @FXML private TextField StudentIDTextField;
    @FXML private TextField PhoneNumberTextField;
    @FXML private TextField AddressTextField;
    @FXML private TextField ReasonTextField;
    @FXML private TextField AmountOfAbsenceTextField;
    @FXML private TextField FromSemesterTextField;
    @FXML private TextField FromAcademicYearTextField;
    @FXML private TextField ToSemesterTextField;
    @FXML private TextField ToAcademicYearTextField;
    @FXML private TextField AtSemesterTextField;
    @FXML private TextField AtAcademicYearTextField;

    @FXML private TableView<Course> CourseTableView;
    @FXML private TableColumn<Course, String> CourseCodeColumn;
    @FXML private TableColumn<Course, String> LecturerNameColumn;
    @FXML private TableColumn<Course, Object> MoreColumn;
    @FXML private TextField CourceCodeTextField;
    @FXML private TextField LecturerNameTextField;

    @FXML private Label AttachFileNameLabel;
    @FXML private Label SignatureFileNameLabel;

    private UserList userList;
    private Student student;
    private CourseList courseList;
    private LeaveOfAbsenceList leaveOfAbsenceList;
    private ArrayList<Course> courses = new ArrayList<Course>();

    private File attachFile;
    private File eSignatureFile;

    private Validator validator = new Validator();

    @FXML
    public void initialize() {
        userList = new UserList();
        courseList = new CourseList();
        leaveOfAbsenceList = new LeaveOfAbsenceList();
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
    }

    public void setTableViewData() {
        CourseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("code"));
        LecturerNameColumn.setCellValueFactory(new PropertyValueFactory<>("lecturer"));
        MoreColumn.setCellValueFactory(data -> {
            Label label = new Label("ยกเลิก");
            ObservableList<String> style = label.getStyleClass();

            style.add("text-sm");
            style.add("badge-red");
            label.getStylesheets().add("-fx-cursor: point");

            label.setOnMouseClicked(e -> {
                removeCourse(data.getValue().getId());
                setTableViewData();
            });

            return new SimpleObjectProperty<>(label);
        });

        CourseTableView.getItems().clear();

        for (Course course : courses)
            CourseTableView.getItems().add(course);
    }

    public boolean isCourseExist(String courseId) {
        for (Course course : courses) {
            if (course.isCode(courseId))
                return true;
        }

        return false;
    }

    @FXML
    private void onClickAddCourse() {
        String id = UUID.randomUUID().toString();
        String code = CourceCodeTextField.getText();
        String lecturerName = LecturerNameTextField.getText();

        if (code.isEmpty() || lecturerName.isEmpty()) {
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        if (isCourseExist(code)) {
            FXAlert.showWarning("รหัสวิชานี้มีอยู่ในตารางแล้ว");
            return;
        }

        if (courses.size() == 10) {
            FXAlert.showWarning("เพิ่มได้สูงสุด 10 วิชาเท่านั้น");
            return;
        }

        courses.add(
                new Course(
                        id,
                        code,
                        lecturerName,
                        null
                )
        );

        setTableViewData();
        clearAddCourseTextFields();
    }

    private void removeCourse(String id) {
        for (int i = 0; i < courses.size(); ++i) {
            if (courses.get(i).isId(id)) {
                courses.remove(i);
                break;
            }
        }

        setTableViewData();
    }

    private void clearAddCourseTextFields() {
        CourceCodeTextField.clear();
        LecturerNameTextField.clear();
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

        AcademicLevelListComboBox.getSelectionModel().selectFirst();
        PhoneNumberTextField.clear();
        ReasonTextField.clear();
        AddressTextField.clear();
        AmountOfAbsenceTextField.clear();
        FromSemesterTextField.clear();
        FromAcademicYearTextField.clear();
        ToSemesterTextField.clear();
        ToAcademicYearTextField.clear();
        AtSemesterTextField.clear();
        AtAcademicYearTextField.clear();
        courses.clear();
        attachFile = null;
        eSignatureFile = null;
        AttachFileNameLabel.setText("โปรดเลือกไฟล์ PDF (ขนาดไม่เกิน 1 MB)");
        SignatureFileNameLabel.setText("โปรดเลือกไฟล์รูปภาพ (ขนาดไม่เกิน 1 MB)");

        setTableViewData();
        clearAddCourseTextFields();
    }

    @FXML
    private void onClickCreateForm() {
        Integer academicLevel = AcademicLevelListComboBox.getSelectionModel().getSelectedItem();
        String phoneNumber = PhoneNumberTextField.getText().trim();
        String reason = ReasonTextField.getText().trim();
        String address = AddressTextField.getText().trim();
        Integer amountOfAbsence= 0;
        Integer fromSemester = 0;
        Integer fromAcademicYear = 0;
        Integer toSemester = 0;
        Integer toAcademicYear = 0;
        Integer atSemester = 0;
        Integer atAcademicYear = 0;


        if (phoneNumber.length() != 10 || !validator.isNumber(phoneNumber)) {
            FXAlert.showWarning("รูปแบบเบอร์มือถือไม่ถูกต้อง (10 หลัก)");
            return;
        }

        if (address.isEmpty()) {
            FXAlert.showWarning("กรุณากรอกที่อยู่");
            return;
        }

        if (reason.isEmpty()) {
            FXAlert.showWarning("กรุณากรอกเหตุผล");
            return;
        }

        try {
            amountOfAbsence = Integer.parseInt(AmountOfAbsenceTextField.getText().trim());

            if (amountOfAbsence <= 0) {
                FXAlert.showWarning("จำนวนภาคที่ลาต้องอย่างน้อย 1 ภาคเรียน");
                return;
            }
        } catch (NumberFormatException e) {
            FXAlert.showWarning("จำนวนภาคที่ลาต้องเป็นตัวเลขเท่านั้น");
            return;
        }

        try {
            fromSemester = Integer.parseInt(FromSemesterTextField.getText().trim());

            if (fromSemester < 1 || fromSemester > 2) {
                FXAlert.showWarning("ภาคเรียนต้องเป็น 1 หรือ 2 เท่านั้น (เริ่ม)");
                return;
            }
        } catch (NumberFormatException e) {
            FXAlert.showWarning("ภาคเรียนต้องเป็นตัวเลขเท่านั้น (เริ่ม)");
            return;
        }

        try {
            fromAcademicYear = Integer.parseInt(FromAcademicYearTextField.getText().trim());
        } catch (NumberFormatException e) {
            FXAlert.showWarning("ปีการศึกษาต้องเป็นตัวเลขเท่านั้น (เริ่ม)");
            return;
        }

        try {
            toSemester = Integer.parseInt(ToSemesterTextField.getText().trim());

            if (toSemester < 1 || toSemester > 2) {
                FXAlert.showWarning("ภาคเรียนต้องเป็น 1 หรือ 2 เท่านั้น (ถึง)");
                return;
            }
        } catch (NumberFormatException e) {
            FXAlert.showWarning("ภาคเรียนต้องเป็นตัวเลขเท่านั้น (ถึง)");
            return;
        }

        try {
            toAcademicYear = Integer.parseInt(ToAcademicYearTextField.getText().trim());
        } catch (NumberFormatException e) {
            FXAlert.showWarning("ปีการศึกษาต้องเป็นตัวเลขเท่านั้น (ถึง)");
            return;
        }

        try {
            atSemester = Integer.parseInt(AtSemesterTextField.getText().trim());

            if (atSemester < 1 || atSemester > 2) {
                FXAlert.showWarning("ภาคเรียนต้องเป็น 1 หรือ 2 เท่านั้น (ถึง)");
                return;
            }
        } catch (NumberFormatException e) {
            FXAlert.showWarning("ภาคเรียนต้องเป็นตัวเลขเท่านั้น (ถึง)");
            return;
        }

        try {
            atAcademicYear = Integer.parseInt(AtAcademicYearTextField.getText().trim());
        } catch (NumberFormatException e) {
            FXAlert.showWarning("ปีการศึกษาต้องเป็นตัวเลขเท่านั้น (ปัจจุบัน)");
            return;
        }

        if (eSignatureFile == null) {
            FXAlert.showWarning("กรุณาอัพไฟล์ลายเซ็นต์");
            return;
        }

        boolean isConfirm = FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?");

        if (!isConfirm)
            return;

        String requestId = UUID.randomUUID().toString();
        Long timestamp = Utils.getTimestampNow();

        String sourcePath = "data/requests/prototype-forms/LEAVE_OF_ABSENCE.pdf";
        String destPath = "data/requests/attach-files/" + requestId + ".pdf";

        try {
            LeaveOfAbsence request = new LeaveOfAbsence(
                    requestId,
                    RequestStatus.NEW_REQUEST,
                    RequestStatusDetail.PENDING_TO_ADVISOR,
                    null,
                    student,
                    academicLevel,
                    phoneNumber,
                    reason,
                    student.getAdvisor(),
                    null,
                    destPath,
                    timestamp,
                    timestamp,
                    address,
                    amountOfAbsence,
                    fromSemester,
                    fromAcademicYear,
                    toSemester,
                    toAcademicYear,
                    atSemester,
                    atAcademicYear,
                    courses
            );

            leaveOfAbsenceList.add(request);
            leaveOfAbsenceList.save();

            for (Course course : courses) {
                course.setRequestId(requestId);
                courseList.add(course);
            }

            courseList.save();

            // request to pdf
            PDFWriter pdf = new PDFWriter(sourcePath, destPath);

            pdf.writeHeaderRequestForm(request);
            pdf.write("ADDRESS", address);
            pdf.write("AMOUNT_OF_ABSENCE", amountOfAbsence.toString());
            pdf.write("FROM_SEMESTER", fromSemester.toString());
            pdf.write("FROM_ACADEMIC_YEAR", fromAcademicYear.toString());
            pdf.write("TO_SEMESTER", toSemester.toString());
            pdf.write("TO_ACADEMIC_YEAR", toAcademicYear.toString());
            pdf.write("AT_SEMESTER", atSemester.toString());
            pdf.write("AT_ACADEMIC_YEAR", atAcademicYear.toString());

            for (int i = 1; i <= courses.size(); ++i) {
                pdf.write("COURSE_ID_" + i, courses.get(i - 1).getCode());
                pdf.write("LECTURER_" + i, courses.get(i - 1).getLecturer());
            }

            pdf.writeSignature("STUDENT_SIGNATURE", eSignatureFile);

            if (attachFile != null)
                pdf.merge(new PdfDocument(new PdfReader(attachFile)));

            pdf.close();

            FXRouter.goTo("student/request-list");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
