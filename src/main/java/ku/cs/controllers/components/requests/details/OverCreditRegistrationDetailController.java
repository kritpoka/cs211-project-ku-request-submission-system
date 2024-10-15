package ku.cs.controllers.components.requests.details;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ku.cs.models.requests.types.OverCreditRegistration;
import ku.cs.models.requests.types.Request;

public class OverCreditRegistrationDetailController {
    @FXML private TextField PhoneNumberTextField;
    @FXML private TextField EmailTextField;
    @FXML private TextField ReasonTextField;
    @FXML private TextField SemesterTextField;
    @FXML private TextField AcademicYearTextField;
    @FXML private TextField FromCreditTextField;
    @FXML private TextField ToCreditTextField;

    private OverCreditRegistration request;

    public void init(Request request) {
        this.request = (OverCreditRegistration) request;

        setRequestInfo();
    }

    private void setRequestInfo() {
        PhoneNumberTextField.setText(request.getPhoneNumber());
        EmailTextField.setText(request
                .getStudent()
                .getEmail()
        );
        ReasonTextField.setText(request.getReason());
        SemesterTextField.setText(request.getSemester().toString());
        AcademicYearTextField.setText(request.getAcademicYear().toString());
        FromCreditTextField.setText(request.getFromCredit().toString());
        ToCreditTextField.setText(request.getToCredit().toString());
    }
}
