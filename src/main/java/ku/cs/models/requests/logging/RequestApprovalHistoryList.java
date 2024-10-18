package ku.cs.models.requests.logging;

import ku.cs.models.requests.enums.RequestApprovalLevel;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.services.Utils;
import ku.cs.services.datasources.requests.logging.RequestApprovalHistoryListDatasource;

import java.util.ArrayList;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class RequestApprovalHistoryList {
    private ArrayList<RequestApprovalHistory> histories;
    private RequestApprovalHistoryListDatasource datasource;

    public RequestApprovalHistoryList(){
        datasource = new RequestApprovalHistoryListDatasource(
          "data/requests/logging",
          "request-approval-history-list.csv"
        );
        histories = datasource.read();
    }

    public void save(){
        datasource.write(histories);
    }

    @SafeVarargs
    private RequestApprovalHistory findOne(Predicate<RequestApprovalHistory>... predicates) {
        Predicate<RequestApprovalHistory> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return histories
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public RequestApprovalHistory findById(String id){

        return findOne(history -> history.isId(id));
    }

    public ArrayList<RequestApprovalHistory> getHistories() {
        return histories;
    }

    public RequestApprovalHistory addHistory(String requestId, String firstName, String lastName, RequestStatus status) {
        String id = UUID.randomUUID().toString();
        Long createAt = Utils.getTimestampNow();

        RequestApprovalHistory history = new RequestApprovalHistory(
                id,
                requestId,
                firstName,
                lastName,
                status,
                createAt
        );

        histories.add(history);
        save();

        return history;
    }
}
