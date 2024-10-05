package ku.cs.models.requests.types;

import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.enums.RequestType;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

import java.util.ArrayList;

public class LateRegistration extends Request {
    public LateRegistration(String id, RequestStatus status, RequestStatusDetail statusDetail, String rejectReason, Student student, Integer academicLevel, String email, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprover> approvers, String attachFile, Long createdAt, Long updatedAt) {
        super(id, RequestType.LATE_REGISTRATION, status, statusDetail, rejectReason, student, academicLevel, email, phoneNumber, reason, advisor, approvers, attachFile, createdAt, updatedAt);
    }
}
