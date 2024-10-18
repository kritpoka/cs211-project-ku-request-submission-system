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
import ku.cs.models.users.UserList;
import ku.cs.models.users.enums.UserRole;
import ku.cs.services.Utils;
import ku.cs.services.comparators.ReportCountComparator;
import ku.cs.services.filters.users.FilterUserByDepartment;
import ku.cs.services.filters.users.FilterUserByFaculty;
import ku.cs.services.filters.users.FilterUserByLoggedIn;
import ku.cs.services.filters.users.FilterUserByRole;

import java.util.*;

public class UserCountListController {
    @FXML TableView<Report> Table;
    @FXML TableColumn<Report, String> ListNameColumn;
    @FXML TableColumn<Report, Integer> CountColumn;

    @FXML Label CountLabel;
    @FXML MenuButton FiltersMenuButton;

    UserList userList;
    FacultyList facultyList;
    DepartmentList departmentList;

    private enum Filter {
        FILTER_BY_ROLE,
        FILTER_BY_FACULTY,
        FILTER_BY_DEPARTMENT
    }

    private HashMap<String, Filter> filters = new LinkedHashMap<>() {
        {
            put("บทบาท", Filter.FILTER_BY_ROLE);
            put("คณะ", Filter.FILTER_BY_FACULTY);
            put("ภาควิชา", Filter.FILTER_BY_DEPARTMENT);
        }
    };

    @FXML
    public void initialize() {
        userList = new UserList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        setTableView(Filter.FILTER_BY_ROLE);
        setFiltersMenuButton();
    }

    private void setTableView(Filter filter) {
        ListNameColumn.setCellValueFactory(new PropertyValueFactory<Report, String>("name"));
        CountColumn.setCellValueFactory(new PropertyValueFactory<Report, Integer>("count"));

        Table.getItems().clear();

        ArrayList<Report> reports = new ArrayList<>();

        switch (filter) {
            case FILTER_BY_ROLE:
                for (UserRole role : UserRole.values()) {
                    reports.add(
                            new Report(
                                    Utils.getRoleLabel(role),
                                    userList.getUsers(
                                            new FilterUserByLoggedIn(),
                                            new FilterUserByRole(role)
                                    ).size()
                            )
                    );
                }
                break;

            case FILTER_BY_FACULTY:
                for (Faculty faculty : facultyList.getFaculties()) {
                    reports.add(
                            new Report(
                                    faculty.getName(),
                                    userList.getUsers(
                                            new FilterUserByLoggedIn(),
                                            new FilterUserByRole(
                                                    UserRole.ADVISOR,
                                                    UserRole.FACULTY_STAFF,
                                                    UserRole.DEPARTMENT_STAFF
                                            ),
                                            new FilterUserByFaculty(faculty)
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
                                    userList.getUsers(
                                            new FilterUserByLoggedIn(),
                                            new FilterUserByRole(
                                                    UserRole.ADVISOR,
                                                    UserRole.DEPARTMENT_STAFF
                                            ),
                                            new FilterUserByDepartment(department)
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

    private void reloadUserList() {
        userList = new UserList();
    }

    private void setFiltersMenuButton() {
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String key = ((MenuItem)e.getSource()).getText();

                FiltersMenuButton.setText(key);

                reloadUserList();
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
