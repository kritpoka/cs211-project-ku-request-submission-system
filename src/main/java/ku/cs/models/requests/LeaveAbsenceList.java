package ku.cs.models.requests;

import ku.cs.models.requests.types.LeaveAbsence;
import ku.cs.services.datasources.requests.LeaveAbsenceListDatasource;

import java.util.ArrayList;

public class LeaveAbsenceList {
    private ArrayList<LeaveAbsence> leaveAbsences;
    private LeaveAbsenceListDatasource datasource;

    public LeaveAbsenceList() {
        datasource = new LeaveAbsenceListDatasource(
                "data/requests",
                "leave-absence-list.csv"
        );
        leaveAbsences = datasource.read();
    }

    public void save(){
        datasource.write(leaveAbsences);
    }

    public ArrayList<LeaveAbsence> getLeaveAbsences() {
        return leaveAbsences;
    }

    public void add(LeaveAbsence leaveAbsence){
        leaveAbsences.add(leaveAbsence);
    }
}
