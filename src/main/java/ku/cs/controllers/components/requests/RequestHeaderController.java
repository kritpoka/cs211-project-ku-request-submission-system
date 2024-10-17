package ku.cs.controllers.components.requests;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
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

    private Request request;

    public void init(Request request) {
        this.request = request;

        setHeaderInfo();
    }

    private void setHeaderInfo() {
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

        setStatusLabelStyle();
        setStatusDetailLabelStyle();
    }

    private void setStatusLabelStyle() {
        String styleClass = "";
        RequestStatus status = request.getStatus();

        if (status.equals(RequestStatus.NEW_REQUEST))
            styleClass = "badge-blue";
        else if (status.name().contains("ACCEPT"))
            styleClass = "badge-green";
        else
            styleClass = "badge-red";

        StatusLabel.getStyleClass().clear();
        StatusLabel.getStyleClass().add(styleClass);
    }

    private void setStatusDetailLabelStyle() {
        String styleClass = "";
        RequestStatusDetail status = request.getStatusDetail();

        switch (status) {
            case DONE -> styleClass = "badge-green";
            case REJECTED -> styleClass = "badge-red";
            default -> styleClass = "badge-primary";
        }

        StatusDetailLabel.getStyleClass().clear();
        StatusDetailLabel.getStyleClass().add(styleClass);
    }
}