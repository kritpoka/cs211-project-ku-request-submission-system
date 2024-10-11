package ku.cs.models.requests;

import ku.cs.models.requests.enums.RequestApprovalLevel;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.logging.RequestApprovalHistory;
import ku.cs.models.requests.logging.RequestApprovalHistoryList;
import ku.cs.models.requests.types.Request;
import ku.cs.services.Utils;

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
    private RequestApprovalHistoryList requestApprovalHistoryList;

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

    public void saveAll() {
        lateRegistrationRequests.save();
        leaveOfAbsenceList.save();
        overCreditRegistrationList.save();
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

    public void rejectRequest(String requestId, RequestStatus status, String reason, String firstName, String lastName, RequestApprovalLevel level) {
        Request request = (Request)findById(requestId);

        if (request == null)
            throw new IllegalArgumentException("ไม่พบใบคำร้องที่คุณเลือก");

        if (reason.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกเหตุผล");

        requestApprovalHistoryList = new RequestApprovalHistoryList();
        RequestApprovalHistory approvalHistory = requestApprovalHistoryList.addHistory(
                requestId,
                firstName,
                lastName,
                level,
                false
        );

        request.addApprovalHistory(approvalHistory);
        request.setRejectReason(reason);
        request.setStatus(status);
        request.setStatusDetail(RequestStatusDetail.REJECTED);
        request.setUpdatedAt(Utils.getTimestampNow());
        saveAll();
    }

    public void acceptRequest(String requestId, RequestStatus status, RequestStatusDetail statusDetail, String firstName, String lastName, RequestApprovalLevel level) {
        Request request = (Request)findById(requestId);

        if (request == null)
            throw new IllegalArgumentException("ไม่พบใบคำร้องที่คุณเลือก");

        requestApprovalHistoryList = new RequestApprovalHistoryList();
        RequestApprovalHistory approvalHistory = requestApprovalHistoryList.addHistory(
                requestId,
                firstName,
                lastName,
                level,
                true
        );

        request.addApprovalHistory(approvalHistory);
        request.setStatus(status);
        request.setStatusDetail(statusDetail);
        request.setUpdatedAt(Utils.getTimestampNow());
        saveAll();
    }
}
