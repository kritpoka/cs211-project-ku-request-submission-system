package ku.cs.models.requests;

import ku.cs.models.requests.types.LateRegistration;
import ku.cs.models.requests.types.LeaveOfAbsence;
import ku.cs.services.datasources.requests.LateRegistrationListDatasource;
import ku.cs.services.datasources.requests.LeaveOfAbsenceListDatasource;

import java.util.ArrayList;

public class LeaveOfAbsenceList {
    private ArrayList<LeaveOfAbsence> requests;
    private LeaveOfAbsenceListDatasource datasource;

    public LeaveOfAbsenceList() {
        datasource = new LeaveOfAbsenceListDatasource(
                "data/requests",
                "leave-of-absence-list.csv"
        );
        requests = datasource.read();
    }

    public void save() {
        datasource.write(requests);
    }

    public void add(LeaveOfAbsence request) {
        requests.add(request);
    }

    public ArrayList<LeaveOfAbsence> getRequests() {
        return requests;
    }
}
