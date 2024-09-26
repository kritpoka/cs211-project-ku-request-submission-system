package ku.cs.models.requests;

import java.util.ArrayList;

public class RequestList {
    private ArrayList<Object> requests;
    private PostponeTuitionList postponeTuitionList;

    public RequestList() {
        postponeTuitionList = new PostponeTuitionList();

        requests = new ArrayList<>(){{
            addAll(postponeTuitionList.getPostponeTuitions());
        }};
    }

    public void saveAll(){
        postponeTuitionList.save();
    }

    public ArrayList<Object> getRequests() {
        return requests;
    }
}
