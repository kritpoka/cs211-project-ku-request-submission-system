package ku.cs.models.requests.types;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Utils;

import java.util.ArrayList;

public class Request {
    private String id;
    private RequestStatus status;
    private RequestStatusDetail statusDetail;
    private String rejectReason;

    private Student student;
    private Integer academicYear;
    private String email;
    private String phoneNumber;
    private String reason;

    private Advisor advisor;
    private ArrayList<RequestApprover> approvers;

    private Long createdAt;
    private Long updatedAt;

    public Request(String id, RequestStatus status, RequestStatusDetail description, String rejectReason, Student student, Integer academicYear, String email, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprover> approvers, Long createdAt, Long updatedAt) {
        this.id = id;
        this.status = status;
        this.statusDetail = description;
        this.rejectReason = rejectReason;
        this.student = student;
        this.academicYear = academicYear;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.reason = reason;
        this.advisor = advisor;
        this.approvers = approvers;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public String getStatusLabel() {
        return Utils.getRequestStatusLabel(status);
    }

    public RequestStatusDetail getStatusDetail() {
        return statusDetail;
    }

    public String getStatusDetailLabel() {
        return Utils.getRequestStatusDetailLabel(statusDetail);
    }

    public String getRejectReason() {
        return rejectReason;
    }

    public Student getStudent() {
        return student;
    }

    public Integer getAcademicYear() {
        return academicYear;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getReason() {
        return reason;
    }

    public Advisor getAdvisor() {
        return advisor;
    }

    public ArrayList<RequestApprover> getApprovers() {
        return approvers;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public Long getUpdatedAt() {
        return updatedAt;
    }

    public void addApprover(RequestApprover approver) {
        this.approvers.add(approver);
    }

    public boolean isRequestStatus(RequestStatus status) {
        return this.status.equals(status);
    }

    public boolean isRequestStatusDetail(RequestStatusDetail statusDetail) {
        return this.statusDetail.equals(statusDetail);
    }
}