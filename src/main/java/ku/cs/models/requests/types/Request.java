package ku.cs.models.requests.types;

import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.enums.RequestApproverStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestType;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Approver;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Utils;

import java.util.ArrayList;
import java.util.UUID;

public class Request {
    private String id;
    private RequestType type;
    private RequestStatus status;
    private RequestStatusDetail statusDetail;
    private String rejectReason;

    private Student student;
    private Integer academicLevel;
    private String phoneNumber;
    private String reason;

    private Advisor advisor;
    private ArrayList<RequestApprover> approvers;

    private String attachFile;

    private Long createdAt;
    private Long updatedAt;

    public Request(String id, RequestType type, RequestStatus status, RequestStatusDetail statusDetail, String rejectReason, Student student, Integer academicLevel, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprover> approvers, String attachFile, Long createdAt, Long updatedAt) {
        this.id = id;
        this.type = type;
        this.status = status;
        this.statusDetail = statusDetail;
        this.rejectReason = rejectReason;
        this.student = student;
        this.academicLevel = academicLevel;
        this.phoneNumber = phoneNumber;
        this.reason = reason;
        this.advisor = advisor;
        this.approvers = approvers == null ? new ArrayList<>() : approvers;
        this.attachFile = attachFile;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public RequestType getType() {
        return type;
    }

    public String getTypeLabel() {
        return Utils.getRequestTypeLabel(this.type);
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

    public Integer getAcademicLevel() {
        return academicLevel;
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

    public String getAttachFile() {
        return attachFile;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public Long getUpdatedAt() {
        return updatedAt;
    }

    public void addApprover(RequestApprover approver) {
        approvers.add(approver);
    }

    public boolean isId(String id) {
        return this.getId().equals(id);
    }

    public boolean isRequestStatus(RequestStatus status) {
        return this.status.equals(status);
    }

    public boolean isRequestStatusDetail(RequestStatusDetail statusDetail) {
        return this.statusDetail.equals(statusDetail);
    }

    public boolean isType(RequestType type) {
        return this.type.equals(type);
    }

    public boolean isStatus(RequestStatus status) {
        if (status == null)
            return true;

        return this.status.equals(status);
    }

    public boolean isStatusDetail(RequestStatusDetail statusDetail) {
        return this.statusDetail.equals(statusDetail);
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public void setStatusDetail(RequestStatusDetail statusDetail) {
        this.statusDetail = statusDetail;
    }

    public void setRejectReason(String rejectReason) {
        this.rejectReason = rejectReason;
    }
}