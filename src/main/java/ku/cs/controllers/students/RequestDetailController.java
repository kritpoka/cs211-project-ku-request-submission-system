package ku.cs.controllers.students;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import ku.cs.controllers.components.requests.RequestHeaderController;
import ku.cs.controllers.components.requests.RequestPdfViewerController;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.types.Request;
import ku.cs.services.FXRouter;

import java.io.File;
import java.io.IOException;

public class RequestDetailController {
    @FXML private RequestHeaderController RequestHeaderController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;
    @FXML private VBox RejectReasonView;
    @FXML private Label RejectReasonLabel;


    private RequestList requestList;
    private Request request;

    @FXML
    private void initialize() {
        requestList = new RequestList();
        request = (Request) requestList.findRequestById((String)FXRouter.getData());

        RequestHeaderController.init(request);
        RequestPdfViewerController.init(new File(request.getAttachFile()));

        String rejectReason = request.getRejectReason();

        RejectReasonLabel.setText(
                rejectReason.isEmpty() ? "คำร้องยังไม่ถูกปฏิเสธ" : rejectReason
        );
    }

    @FXML
    private void onClickBack() {
        try {
            FXRouter.goTo("student/request-list");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
