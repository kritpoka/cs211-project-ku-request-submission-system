package ku.cs.models.requests.types;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestType;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

import java.util.ArrayList;

public class LateRegistration extends Request {
    private String attachFile;


    public LateRegistration(String id, RequestStatus status, RequestStatusDetail statusDetail, String rejectReason, Student student, Integer academicLevel, String email, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprover> approvers, Long createdAt, Long updatedAt, String attachFile) {
        super(id, RequestType.LATE_REGISTRATION, status, statusDetail, rejectReason, student, academicLevel, email, phoneNumber, reason, advisor, approvers, createdAt, updatedAt);
        this.attachFile = attachFile;
    }

    public String getAttachFile() {
        return attachFile;
    }
}
