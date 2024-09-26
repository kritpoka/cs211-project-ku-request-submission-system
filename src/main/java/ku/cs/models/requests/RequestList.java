package ku.cs.models.requests;

import java.util.ArrayList;

public class RequestList {
    private ArrayList<Object> requests;

    private LateRegistrationList lateRegistrationList;
    private PostponeTuitionList postponeTuitionList;

    public RequestList() {
        lateRegistrationList = new LateRegistrationList();
        postponeTuitionList = new PostponeTuitionList();

        requests = new ArrayList<>(){{
            addAll(lateRegistrationList.getLateRegistrations());
            addAll(postponeTuitionList.getPostponeTuitions());
        }};
    }

    public void saveAll(){
        lateRegistrationList.save();
        postponeTuitionList.save();
    }

    public ArrayList<Object> getRequests() {
        return requests;
    }
}
