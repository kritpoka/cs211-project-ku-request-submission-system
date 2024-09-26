package ku.cs.models.requests.forms.types;

import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.forms.enums.RequestDescription;
import ku.cs.models.requests.forms.enums.RequestStatus;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

import java.util.ArrayList;

public class LateRegistration extends Request {
    private String attachFile;

    public LateRegistration(String id, RequestStatus status, RequestDescription description, String rejectReason, Student student, Integer academicYear, String email, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprover> approvers, Long createdAt, Long updatedAt, String attachFile) {
        super(id, status, description, rejectReason, student, academicYear, email, phoneNumber, reason, advisor, approvers, createdAt, updatedAt);
        this.attachFile = attachFile;
    }

    public String getAttachFile() {
        return attachFile;
    }
}
