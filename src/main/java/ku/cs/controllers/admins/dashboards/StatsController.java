package ku.cs.controllers.admins.dashboards;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.requests.RequestList;
import ku.cs.models.users.UserList;
import ku.cs.services.filters.users.FilterUserByLoggedIn;

public class StatsController {
    @FXML private Label AllUserCountLabel;
    @FXML private Label AllRequestCountLabel;
    @FXML private Label AllFacultyCountLabel;
    @FXML private Label AllDepartmentCountLabel;

    private UserList userList;
    private RequestList requestList;
    private FacultyList facultyList;
    private DepartmentList departmentList;

    @FXML
    public void initialize() {
        userList = new UserList();
        requestList = new RequestList();
        facultyList = new FacultyList();
        departmentList = new DepartmentList();

        setStatsLabel();
    }

    private void setStatsLabel() {
        AllUserCountLabel.setText(
                String.valueOf(userList.getUsers(new FilterUserByLoggedIn()).size())
        );
        AllRequestCountLabel.setText(
                String.valueOf(requestList.getRequests().size())
        );
        AllFacultyCountLabel.setText(
                String.valueOf(facultyList.getFaculties().size())
        );
        AllDepartmentCountLabel.setText(
                String.valueOf(departmentList.getDepartments().size())
        );
    }
}
