package ku.cs.models.requests;

import java.util.ArrayList;

public class RequestList {
    private ArrayList<Object> requests;
    private LateRegistrationList lateRegistrationRequests;

    public RequestList() {
        lateRegistrationRequests = new LateRegistrationList();

        requests = new ArrayList<>() {
            {
                addAll(lateRegistrationRequests.getRequests());
            }
        };
    }

    public ArrayList<Object> getRequests() {
        return requests;
    }
}
