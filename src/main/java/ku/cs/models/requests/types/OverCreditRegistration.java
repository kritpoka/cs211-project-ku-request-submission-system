package ku.cs.models.requests.types;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.enums.RequestType;
import ku.cs.models.requests.logging.RequestApprovalHistory;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

import java.util.ArrayList;

public class OverCreditRegistration extends Request {
    private String email;
    private Integer semester;
    private Integer academicYear;
    private Integer fromCredit;
    private Integer toCredit;

    public OverCreditRegistration(String id, RequestStatus status, RequestStatusDetail statusDetail, String rejectReason, Student student, Integer academicLevel, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprovalHistory> approvalHistories, String attachFile, Long createdAt, Long updatedAt, String email, Integer semester, Integer academicYear, Integer fromCredit, Integer toCredit) {
        super(id, RequestType.OVER_CREDIT_REGISTRATION, status, statusDetail, rejectReason, student, academicLevel, phoneNumber, reason, advisor, approvalHistories, attachFile, createdAt, updatedAt);
        this.email = email;
        this.semester = semester;
        this.academicYear = academicYear;
        this.fromCredit = fromCredit;
        this.toCredit = toCredit;
    }

    public String getEmail() {
        return email;
    }

    public Integer getSemester() {
        return semester;
    }

    public Integer getAcademicYear() {
        return academicYear;
    }

    public Integer getFromCredit() {
        return fromCredit;
    }

    public Integer getToCredit() {
        return toCredit;
    }
}
