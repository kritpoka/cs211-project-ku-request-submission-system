package ku.cs.controllers.students;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import ku.cs.controllers.components.requests.RequestHeaderController;
import ku.cs.controllers.components.requests.RequestPdfViewerController;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.logging.RequestApprovalHistory;
import ku.cs.models.requests.types.Request;
import ku.cs.services.FXRouter;
import ku.cs.services.Utils;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class RequestDetailController {
    @FXML private RequestHeaderController RequestHeaderController;
    @FXML private RequestPdfViewerController RequestPdfViewerController;

    @FXML private TableView<RequestApprovalHistory> Table;
    @FXML private TableColumn<RequestApprovalHistory, Integer> IDColumn;
    @FXML private TableColumn<RequestApprovalHistory, String> NameColumn;
    @FXML private TableColumn<RequestApprovalHistory, String> LevelColumn;
    @FXML private TableColumn<RequestApprovalHistory, Label> StatusColumn;
    @FXML private TableColumn<RequestApprovalHistory, String> CreatedAtColumn;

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
        RequestPdfViewerController.init(new File(request.getAttachFile()));
        setTableViewData();
        setRejectReason();
    }

    private void setTableViewData() {
        IDColumn.setCellValueFactory(data -> {
            return new SimpleIntegerProperty(
                    Table
                            .getItems()
                            .indexOf(data.getValue()) + 1
            ).asObject();
        });
        NameColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getFullName());
        });
        LevelColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(data.getValue().getLevelLabel());
        });
        StatusColumn.setCellValueFactory(data -> {
            Label label = new Label(
                    data.getValue().isAccepted() ?
                            "อนุมัติแล้ว" :
                            "ปฏิเสธแล้ว"
            );

            label.getStyleClass().add("text-sm");

            if (data.getValue().isAccepted())
                label.getStyleClass().add("badge-green");
            else
                label.getStyleClass().add("badge-red");

            return new SimpleObjectProperty<>(label);
        });
        CreatedAtColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(Utils.getDateTimeFormatter(data.getValue().getCreatedAt()));
        });

        List<RequestApprovalHistory> histories = request.getApprovalHistories();

        Table.getItems().clear();
        for (RequestApprovalHistory history : histories)
            Table.getItems().add(history);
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
