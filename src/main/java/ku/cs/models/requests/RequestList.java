package ku.cs.models.requests;

import ku.cs.models.faculties.Department;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.roles.Advisor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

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

    @SafeVarargs
    private Object findOne(Predicate<Object>... predicates) {
        Predicate<Object> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return requests
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public Object findById(String id) {
        return findOne(obj -> ((Request)obj).isId(id));
    }

    @SafeVarargs
    public final List<Object> getRequests(Predicate<Object>... predicates) {
        Predicate<Object> allPredicate = Stream.of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return requests.stream().filter(allPredicate).toList();
    }

    public void sort(Comparator cmp) {
        Collections.sort(requests, cmp);
    }

}
