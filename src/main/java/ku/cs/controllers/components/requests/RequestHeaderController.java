package ku.cs.controllers.components.requests;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Utils;

public class RequestHeaderController {
    @FXML private ImageView StudentProfileImage;
    @FXML private Label AuthorLabel;
    @FXML private Label StudentIDLabel;
    @FXML private Label FacultyNameLabel;
    @FXML private Label DepartmentNameLabel;
    @FXML private Label UpdateAtLabel;
    @FXML private Label RequestIDLabel;
    @FXML private Label RequestTypeLabel;
    @FXML private Label StatusLabel;
    @FXML private Label StatusDetailLabel;

    private Object obj;

    public void init(Object obj) {
        this.obj = obj;

        setHeaderInfo();
    }

    private void setHeaderInfo() {
        Request request = (Request) this.obj;
        Student student = request.getStudent();

        Utils.setImageView(StudentProfileImage, student.getProfileImage(), 128, 128, 10);
        AuthorLabel.setText(student.getFullName());
        StudentIDLabel.setText(student.getStudentId());
        FacultyNameLabel.setText(student.getFaculty().getName());
        DepartmentNameLabel.setText(student.getDepartment().getName());
        UpdateAtLabel.setText(Utils.getDateTimeFormatter(request.getUpdatedAt()));
        RequestIDLabel.setText(request.getId());
        RequestTypeLabel.setText(request.getTypeLabel());
        StatusLabel.setText(request.getStatusLabel());
        StatusDetailLabel.setText(request.getStatusDetailLabel());
    }
}