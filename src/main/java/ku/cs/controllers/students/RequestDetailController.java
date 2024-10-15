package ku.cs.controllers.students;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.controllers.components.requests.RequestApprovalHistoryController;
import ku.cs.controllers.components.requests.RequestFormDetailController;
import ku.cs.controllers.components.requests.RequestHeaderController;
import ku.cs.controllers.components.requests.RequestPdfViewerController;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.types.Request;
import ku.cs.services.FXRouter;

import java.io.File;
import java.io.IOException;

public class RequestDetailController {
    @FXML private RequestHeaderController RequestHeaderController;
    @FXML private RequestFormDetailController RequestFormDetailController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;
    @FXML private RequestApprovalHistoryController RequestApprovalHistoryController;

    @FXML private Label RejectReasonLabel;

    private RequestList requestList;
    private Request request;
    private String requestId, backUrl;

    @FXML
    private void initialize() {
        String parameters[] = FXRouter.getData().toString().split("\\|");

        if (parameters.length > 1) {
            requestId = parameters[0];
            backUrl = parameters[1];
        } else {
            requestId = parameters[0];
        }

        requestList = new RequestList();
        request = (Request) requestList.findById(requestId);

        RequestHeaderController.init(request);
        RequestFormDetailController.init(request);
        RequestPdfViewerController.init(new File(request.getAttachFile()));
        RequestApprovalHistoryController.init(request.getApprovalHistories());

        setRejectReason();
    }

    private void setRejectReason() {
        String rejectReason = request.getRejectReason();

        RejectReasonLabel.setText(
                rejectReason.isEmpty() ? "คำร้องยังไม่ถูกปฏิเสธ" : rejectReason
        );
    }

    @FXML
    private void onClickBack() {
        try {
            FXRouter.goTo(backUrl != null ?
                    backUrl :
                    "student/request-list",
                    request.getStudent().getStudentId()
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
