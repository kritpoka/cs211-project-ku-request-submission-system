package ku.cs.models.requests;

import ku.cs.models.requests.types.OverCreditRegistration;
import ku.cs.models.requests.types.Request;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class RequestList {
    private ArrayList<Object> requests;
    private LateRegistrationList lateRegistrationRequests;
    private LeaveOfAbsenceList leaveOfAbsenceList;
    private OverCreditRegistrationList overCreditRegistrationList;

    public RequestList() {
        lateRegistrationRequests = new LateRegistrationList();
        leaveOfAbsenceList = new LeaveOfAbsenceList();
        overCreditRegistrationList = new OverCreditRegistrationList();

        requests = new ArrayList<>() {
            {
                addAll(lateRegistrationRequests.getRequests());
                addAll(leaveOfAbsenceList.getRequests());
                addAll(overCreditRegistrationList.getRequests());
            }
        };
    }

    public ArrayList<Object> getRequests() {
        return requests;
    }

    public Object findRequestById(String id) {
        for (Object obj : requests) {
            Request request = (Request) obj;

            if (request.isId(id))
                return obj;
        }

        return null;
    }

    public void sort(Comparator cmp) {
        Collections.sort(requests, cmp);
    }

    public List<Object> getRequests(Predicate<Object> predicate) {
        return requests.stream().filter(predicate).toList();
    }
}
