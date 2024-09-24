package ku.cs.models.requests;

import ku.cs.models.requests.types.LateRegistration;
import ku.cs.models.requests.types.LeaveAbsence;
import ku.cs.models.requests.types.PostponeTuition;

import java.util.ArrayList;

public class RequestList {
    private ArrayList<Object> requests;

    private LateRegistrationList lateRegistrationList;
    private LeaveAbsenceList leaveAbsenceList;
    private PostponeTuitionList postponeTuitionList;

    public RequestList() {
        lateRegistrationList = new LateRegistrationList();
        leaveAbsenceList = new LeaveAbsenceList();
        postponeTuitionList = new PostponeTuitionList();

        requests = new ArrayList<>(){{
            addAll(lateRegistrationList.getLateRegistrations());
            addAll(leaveAbsenceList.getLeaveAbsences());
            addAll(postponeTuitionList.getPostponeTuitions());
        }};
    }

    public void saveAll(){
        lateRegistrationList.save();
        leaveAbsenceList.save();
        postponeTuitionList.save();
    }
}
