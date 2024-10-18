package ku.cs.models.requests.types;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.enums.RequestType;
import ku.cs.models.requests.logging.RequestApprovalHistory;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

import java.util.ArrayList;

public class LateRegistration extends Request {
    private String email;

    public LateRegistration(String id, RequestStatus status, RequestStatusDetail statusDetail, String rejectReason, Student student, Integer academicLevel, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprovalHistory> histories, String attachFile, Long createdAt, Long updatedAt, String email) {
        super(id, RequestType.LATE_REGISTRATION, status, statusDetail, rejectReason, student, academicLevel, phoneNumber, reason, advisor, histories, attachFile, createdAt, updatedAt);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
