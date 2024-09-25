package ku.cs.models.requests.forms;

import ku.cs.models.requests.enums.RequestDescription;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.users.roles.Approver;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

public class LateRegistration extends Request {
    private String attachFile;

    public LateRegistration(String id, RequestStatus status, RequestDescription description, String rejectReason, Student student, Integer academicYear, String email, String phoneNumber, String reason, Advisor advisor, Approver facultyApprover, Approver departmentApprover, String facultyAttachFile, String departmentAttachFile, Long facultyApprovedAt, Long departmentApprovedAt, Long createdAt, Long updatedAt, String attachFile) {
        super(id, status, description, rejectReason, student, academicYear, email, phoneNumber, reason, advisor, facultyApprover, departmentApprover, facultyAttachFile, departmentAttachFile, facultyApprovedAt, departmentApprovedAt, createdAt, updatedAt);
        this.attachFile = attachFile;
    }

    public String getAttachFile() {
        return attachFile;
    }
}
