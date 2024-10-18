package ku.cs.controllers.components.requests.details;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.requests.types.Course;
import ku.cs.models.requests.types.LeaveOfAbsence;
import ku.cs.models.requests.types.Request;

public class LeaveOfAbsenceDetailController {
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
    @FXML private TableView CourseTableView;
    @FXML private TableColumn<Course, Integer> IDColumn;
    @FXML private TableColumn<Course, String> CourseCodeColumn;
    @FXML private TableColumn<Course, String> LecturerNameColumn;

    private LeaveOfAbsence request;

    public void init(Request request) {
        this.request = (LeaveOfAbsence) request;

        setRequestInfo();
    }

    private void setRequestInfo() {
        PhoneNumberTextField.setText(request.getPhoneNumber());
        AddressTextField.setText(request.getAddress());
        ReasonTextField.setText(request.getReason());
        AmountOfAbsenceTextField.setText(request.getLeaveAmount().toString());
        FromSemesterTextField.setText(request.getFromSemester().toString());
        FromAcademicYearTextField.setText(request.getFromAcademicYear().toString());
        ToSemesterTextField.setText(request.getToSemester().toString());
        ToAcademicYearTextField.setText(request.getToAcademicYear().toString());
        AtSemesterTextField.setText(request.getAtSemester().toString());
        AtAcademicYearTextField.setText(request.getAtAcademicYear().toString());

        setTableViewData();
    }

    public void setTableViewData() {
        IDColumn.setCellValueFactory(data -> {
            return new SimpleIntegerProperty(
                    CourseTableView
                            .getItems()
                            .indexOf(data.getValue()) + 1
            ).asObject();
        });
        CourseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("code"));
        LecturerNameColumn.setCellValueFactory(new PropertyValueFactory<>("lecturer"));

        CourseTableView.getItems().clear();
        for (Course course : request.getCourses())
            CourseTableView.getItems().add(course);
    }
}
