package ku.cs.models.requests.approvers;

import ku.cs.models.requests.enums.RequestApproverStatus;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Utils;
import ku.cs.services.datasources.requests.RequestApproverListDatasource;

import java.util.ArrayList;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class RequestApproverList {
    private ArrayList<RequestApprover> requestApprovers;
    private RequestApproverListDatasource datasource;

    public RequestApproverList(){
        datasource = new RequestApproverListDatasource(
          "data/requests",
          "request-approver-list.csv"
        );
        requestApprovers = datasource.read();
    }

    public void save(){
        datasource.write(requestApprovers);
    }

    @SafeVarargs
    private RequestApprover findOne(Predicate<RequestApprover>... predicates) {
        Predicate<RequestApprover> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return requestApprovers
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public RequestApprover findById(String id){
        return findOne(requestApprover -> requestApprover.isId(id));
    }

    public ArrayList<RequestApprover> getRequestApprovers() {
        return requestApprovers;
    }


    public RequestApprover createApprover(String requestId, Approver approver, RequestApproverStatus status, Long createAt) {
        String id = UUID.randomUUID().toString();

        RequestApprover requestApprover = new RequestApprover(
                id,
                requestId,
                approver,
                status,
                createAt
        );

        requestApprovers.add(requestApprover);
        save();

        return requestApprover;
    }
}
