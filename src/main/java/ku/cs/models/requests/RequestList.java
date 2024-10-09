package ku.cs.models.requests;

import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.approvers.RequestApproverList;
import ku.cs.models.requests.enums.RequestApproverStatus;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.roles.Approver;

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
    private RequestApproverList requestApproverList;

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

    public void rejectRequest(Approver approver, String reason, Long createAt, String requestId) {
        if (reason.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกเหตุผล");

        if (approver == null)
            throw new IllegalArgumentException("กรุณาเลือกผู้อนุมัติ");

        Request request = (Request)findById(requestId);

        if (request == null)
            throw new IllegalArgumentException("ไม่พบใบคำร้องที่คุณเลือก");

        requestApproverList = new RequestApproverList();

        RequestApprover requestApprover = requestApproverList.createApprover(
                requestId,
                approver,
                RequestApproverStatus.REJECT,
                createAt
        );

        request.addApprover(requestApprover);
        request.setRejectReason(reason);
        request.setStatus(RequestStatus.DEPARTMENT_HEAD_REJECTED);
        request.setStatusDetail(RequestStatusDetail.REJECTED);

        saveAll();
    }

    public void approveRequest(Approver approver, Long createAt, String requestId) {
        if (approver == null)
            throw new IllegalArgumentException("กรุณาเลือกผู้อนุมัติ");

        Request request = (Request)findById(requestId);

        if (request == null)
            throw new IllegalArgumentException("ไม่พบใบคำร้องที่คุณเลือก");

        requestApproverList = new RequestApproverList();

        RequestApprover requestApprover = requestApproverList.createApprover(
                requestId,
                approver,
                RequestApproverStatus.ACCEPT,
                createAt
        );

        request.addApprover(requestApprover);
        request.setStatus(RequestStatus.DEPARTMENT_HEAD_ACCEPT);
        request.setStatusDetail(RequestStatusDetail.DONE);

        saveAll();
    }
}
