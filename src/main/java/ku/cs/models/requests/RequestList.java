package ku.cs.models.requests;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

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

    public List<Object> getRequests(Predicate<Object> predicate) {
        return requests.stream().filter(predicate).toList();
    }
}
