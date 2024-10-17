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
import ku.cs.models.requests.types.Course;
import ku.cs.models.requests.CourseList;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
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

        try {
            if (code.isEmpty() || lecturerName.isEmpty())
                throw new IllegalArgumentException("กรอกข้อมูลไม่ครบถ้วน");

            if (isCourseExist(code))
                throw new IllegalArgumentException("รหัสวิชานี้มีอยู่ในตารางแล้ว");

            if (courses.size() >= 10)
                throw new IllegalArgumentException("เพิ่มได้สูงสุด 10 วิชาเท่านั้น");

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
        } catch (IllegalArgumentException e) {
            FXAlert.showWarning(e.getMessage());
        }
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
        if (!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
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
        int academicLevel = AcademicLevelListComboBox.getSelectionModel().getSelectedItem();
        String phoneNumber = PhoneNumberTextField.getText().trim();
        String reason = ReasonTextField.getText().trim();
        String address = AddressTextField.getText().trim();
        int amountOfAbsence = 0;
        int fromSemester = 0;
        int fromAcademicYear = 0;
        int toSemester = 0;
        int toAcademicYear = 0;
        int atSemester = 0;
        int atAcademicYear = 0;

        if (!FXAlert.showConfirmed("คุณแน่ใจแล้วใช่หรือไม่ที่จะดำเนินการสิ่งนี้ ?"))
            return;

        try {
            amountOfAbsence = Integer.parseInt(AmountOfAbsenceTextField.getText().trim());
            fromSemester = Integer.parseInt(FromSemesterTextField.getText().trim());
            fromAcademicYear = Integer.parseInt(FromAcademicYearTextField.getText().trim());
            toSemester = Integer.parseInt(ToSemesterTextField.getText().trim());
            toAcademicYear = Integer.parseInt(ToAcademicYearTextField.getText().trim());
            atSemester = Integer.parseInt(AtSemesterTextField.getText().trim());
            atAcademicYear = Integer.parseInt(AtAcademicYearTextField.getText().trim());

            if (amountOfAbsence < 1)
                throw new IllegalArgumentException("จำนวนภาคที่ลาต้องอย่างน้อย 1 ภาคเรียน");

            if ((fromSemester < 1 || fromSemester > 2) || (toSemester < 1 || toSemester > 2) || (atSemester < 1 || atSemester > 2))
                throw new IllegalArgumentException("ภาคเรียนต้องเป็น 1 หรือ 2 เท่านั้น");

            if (fromAcademicYear < 1 || toAcademicYear < 1 || atAcademicYear < 1)
                throw new IllegalArgumentException("ปีการศึกษาไม่ถูกต้อง");

            if (eSignatureFile == null)
                throw new IllegalArgumentException("กรุณาอัพโหลดไฟล์แนบให้ครบ");

            Request request = leaveOfAbsenceList.createRequest(
                    academicLevel,
                    phoneNumber,
                    reason,
                    address,
                    amountOfAbsence,
                    fromSemester,
                    fromAcademicYear,
                    toSemester,
                    toAcademicYear,
                    atSemester,
                    atAcademicYear,
                    courses,
                    student.getUsername()
            );

            for (Course course : courses) {
                courseList.addNewCourse(
                        course.getId(),
                        course.getCode(),
                        course.getLecturer(),
                        request.getId()
                );
            }
            courseList.save();

            PDFWriter pdf = new PDFWriter(
                    "data/requests/prototype-forms/LEAVE_OF_ABSENCE.pdf",
                    request.getAttachFile()
            );

            pdf.writeHeaderRequestForm(request);
            pdf.write("ADDRESS", address);
            pdf.write("AMOUNT_OF_ABSENCE", String.valueOf(amountOfAbsence));
            pdf.write("FROM_SEMESTER", String.valueOf(fromSemester));
            pdf.write("FROM_ACADEMIC_YEAR", String.valueOf(fromAcademicYear));
            pdf.write("TO_SEMESTER", String.valueOf(toSemester));
            pdf.write("TO_ACADEMIC_YEAR", String.valueOf(toAcademicYear));
            pdf.write("AT_SEMESTER", String.valueOf(atSemester));
            pdf.write("AT_ACADEMIC_YEAR", String.valueOf(atAcademicYear));

            for (int i = 1; i <= courses.size(); ++i) {
                pdf.write("COURSE_ID_" + i, courses.get(i - 1).getCode());
                pdf.write("LECTURER_" + i, courses.get(i - 1).getLecturer());
            }

            pdf.writeSignature("STUDENT_SIGNATURE", eSignatureFile);

            if (attachFile != null)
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
