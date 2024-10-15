package ku.cs.controllers.components.requests;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import ku.cs.models.requests.logging.RequestApprovalHistory;
import ku.cs.services.Utils;

import java.util.List;

public class RequestApprovalHistoryController {
    @FXML private TableView<RequestApprovalHistory> Table;
    @FXML private TableColumn<RequestApprovalHistory, Integer> IDColumn;
    @FXML private TableColumn<RequestApprovalHistory, String> NameColumn;
    @FXML private TableColumn<RequestApprovalHistory, Label> StatusColumn;
    @FXML private TableColumn<RequestApprovalHistory, String> CreatedAtColumn;

    public void init(List<RequestApprovalHistory> histories) {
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
        StatusColumn.setCellValueFactory(data -> {
            Label label = new Label(
                    Utils.getRequestStatusLabel(data.getValue().getStatus())
            );

            label.getStyleClass().add("text-sm");

            if (data.getValue()
                    .getStatus()
                    .toString()
                    .contains("ACCEPT")
            )
                label.getStyleClass().add("badge-green");
            else
                label.getStyleClass().add("badge-red");

            return new SimpleObjectProperty<>(label);
        });
        CreatedAtColumn.setCellValueFactory(data -> {
            return new SimpleStringProperty(Utils.getDateTimeFormatter(data.getValue().getCreatedAt()));
        });

        Table.getItems().clear();
        for (RequestApprovalHistory history : histories)
            Table.getItems().add(history);
    }
}
