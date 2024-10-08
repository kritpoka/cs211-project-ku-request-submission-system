package ku.cs.controllers.admins.dashboards;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import ku.cs.models.admins.Report;
import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.requests.RequestList;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.UserList;
import ku.cs.services.comparators.ReportCountComparator;
import ku.cs.services.filters.requests.FilterRequestByDepartment;
import ku.cs.services.filters.requests.FilterRequestByFaculty;
import ku.cs.services.filters.requests.FilterRequestByStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class AcceptedRequestCountListController {
    @FXML TableView<Report> Table;
    @FXML TableColumn<Report, String> ListNameColumn;
    @FXML TableColumn<Report, Integer> CountColumn;

    @FXML Label CountLabel;
    @FXML MenuButton FiltersMenuButton;

    RequestList requestList;
    FacultyList facultyList;
    DepartmentList departmentList;

    private enum Filter {
        FILTER_BY_FACULTY,
        FILTER_BY_DEPARTMENT
    }

    private HashMap<String, Filter> filters = new LinkedHashMap<>() {
        {
            put("คณะ", Filter.FILTER_BY_FACULTY);
            put("ภาควิชา", Filter.FILTER_BY_DEPARTMENT);
        }
    };

    @FXML
    public void initialize() {
        requestList = new RequestList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        setTableView(Filter.FILTER_BY_FACULTY);
        setFiltersMenuButton();
    }

    private void setTableView(Filter filter) {
        ListNameColumn.setCellValueFactory(new PropertyValueFactory<Report, String>("name"));
        CountColumn.setCellValueFactory(new PropertyValueFactory<Report, Integer>("count"));

        Table.getItems().clear();

        ArrayList<Report> reports = new ArrayList<>();

        switch (filter) {
            case FILTER_BY_FACULTY:
                for (Faculty faculty : facultyList.getFaculties()) {
                    reports.add(
                            new Report(
                                    faculty.getName(),
                                    requestList.getRequests(
                                            new FilterRequestByStatus(RequestStatus.DEAN_ACCEPTED),
                                            new FilterRequestByFaculty(faculty)
                                    ).size()
                            )
                    );
                }
                break;

            case FILTER_BY_DEPARTMENT:
                for (Department department : departmentList.getDepartments()) {
                    reports.add(
                            new Report(
                                    department.getName(),
                                    requestList.getRequests(
                                            new FilterRequestByStatus(RequestStatus.DEPARTMENT_HEAD_ACCEPT),
                                            new FilterRequestByDepartment(department)
                                    ).size()
                            )
                    );
                }

                break;
        }

        Collections.sort(reports, new ReportCountComparator());

        Table.getItems().addAll(reports);
        CountLabel.setText(String.valueOf(reports.size()));
    }

    private void reloadRequestList() {
        requestList = new RequestList();
    }

    private void setFiltersMenuButton() {
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String key = ((MenuItem)e.getSource()).getText();

                FiltersMenuButton.setText(key);

                reloadRequestList();
                setTableView(filters.get(key));
            }
        };

        for (String filter : filters.keySet()) {
            MenuItem menuItem = new MenuItem(filter);

            menuItem.setOnAction(event);
            FiltersMenuButton.getItems().add(menuItem);
        }
    }
}
