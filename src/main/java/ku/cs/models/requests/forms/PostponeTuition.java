package ku.cs.models.requests.forms;

import ku.cs.models.requests.enums.RequestDescription;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.users.roles.Approver;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

public class PostponeTuition extends Request {
    private Integer atSemester;
    private Integer atAcademicYear;

    public PostponeTuition(String id, RequestStatus status, RequestDescription description, String rejectReason, Student student, Integer academicYear, String email, String phoneNumber, String reason, Advisor advisor, Approver facultyApprover, Approver departmentApprover, String facultyAttachFile, String departmentAttachFile, Long facultyApprovedAt, Long departmentApprovedAt, Long createdAt, Long updatedAt, Integer atSemester, Integer atAcademicYear) {
        super(id, status, description, rejectReason, student, academicYear, email, phoneNumber, reason, advisor, facultyApprover, departmentApprover, facultyAttachFile, departmentAttachFile, facultyApprovedAt, departmentApprovedAt, createdAt, updatedAt);
        this.atSemester = atSemester;
        this.atAcademicYear = atAcademicYear;
    }

    public Integer getAtSemester() {
        return atSemester;
    }

    public Integer getAtAcademicYear() {
        return atAcademicYear;
    }
}
