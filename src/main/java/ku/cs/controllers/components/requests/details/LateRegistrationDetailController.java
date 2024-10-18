package ku.cs.controllers.components.requests.details;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ku.cs.models.requests.types.Request;

public class LateRegistrationDetailController {
    @FXML private TextField PhoneNumberTextField;
    @FXML private TextField EmailTextField;
    @FXML private TextField ReasonTextField;

    private Request request;

    public void init(Request request) {
        this.request = request;

        setRequestInfo();
    }

    private void setRequestInfo() {
        PhoneNumberTextField.setText(request.getPhoneNumber());
        EmailTextField.setText(request
                .getStudent()
                .getEmail()
        );
        ReasonTextField.setText(request.getReason());
    }
}
