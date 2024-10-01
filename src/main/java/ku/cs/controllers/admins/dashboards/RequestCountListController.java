package ku.cs.controllers.admins.dashboards;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.admins.Report;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.types.Request;
import ku.cs.services.Utils;
import ku.cs.services.comparators.ReportCountComparator;

import java.util.ArrayList;
import java.util.Collections;

public class RequestCountListController {
    @FXML TableView<Report> Table;
    @FXML TableColumn<Report, String> ListNameColumn;
    @FXML TableColumn<Report, Integer> CountColumn;
    @FXML Label CountLabel;

    RequestList requestList;

    @FXML
    public void initialize() {
        requestList = new RequestList();

        setTableView();
    }

    private void setTableView() {
        ListNameColumn.setCellValueFactory(new PropertyValueFactory<Report, String>("name"));
        CountColumn.setCellValueFactory(new PropertyValueFactory<Report, Integer>("count"));

        Table.getItems().clear();

        ArrayList<Report> reports = new ArrayList<>();

        for (RequestStatus status : RequestStatus.values()) {
            reports.add(
                    new Report(
                            Utils.getRequestStatusLabel(status),
                            requestList.getRequests(obj -> {
                                Request request = (Request) obj;
                                return request.isRequestStatus(status);
                            }).size()
                    )
            );
        }

        Collections.sort(reports, new ReportCountComparator());

        Table.getItems().addAll(reports);
        CountLabel.setText(String.valueOf(reports.size()));
    }
}
