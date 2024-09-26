package ku.cs.models.requests.forms.types;

import ku.cs.models.requests.approvers.RequestApprover;
import ku.cs.models.requests.forms.enums.RequestDescription;
import ku.cs.models.requests.forms.enums.RequestStatus;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

import java.util.ArrayList;

public class Request {
    private String id;
    private RequestStatus status;
    private RequestDescription description;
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

    public Request(String id, RequestStatus status, RequestDescription description, String rejectReason, Student student, Integer academicYear, String email, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprover> approvers, Long createdAt, Long updatedAt) {
        this.id = id;
        this.status = status;
        this.description = description;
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
        return switch (status) {
            case NEW_REQUEST -> "ใบคำร้องใหม่";
            case ADVISOR_ACCEPTED -> "อนุมัติโดยอาจารย์ที่ปรึกษา";
            case ADVISOR_REJECTED -> "ปฏิเสธโดยอาจารย์ที่ปรึกษา";
            case DEPARTMENT_HEAD_ACCEPT -> "อนุมัติโดยหัวหน้าภาควิชา";
            case DEPARTMENT_HEAD_REJECTED -> "ปฏิเสธโดยหัวหน้าภาควิชา";
            case DEAN_ACCEPTED -> "อนุมัติโดยคณบดี";
            case DEAN_REJECTED -> "ปฏิเสธโดยคณบดี";
        };
    }

    public RequestDescription getDescription() {
        return description;
    }

    public String getDescriptionLabel() {
        return switch (description) {
            case PENDING_TO_ADVISOR -> "คำร้องส่งต่อให้อาจารย์ที่ปรึกษา";
            case PENDING_TO_DEPARTMENT_HEAD -> "คำร้องส่งต่อให้หัวหน้าภาควิชา";
            case PENDING_TO_DEAN -> "คำร้องส่งต่อให้คณบดี";
            case DONE -> "คำร้องดำเนินการครบถ้วน";
            case REJECTED -> "คำร้องถูกปฏิเสธ";
        };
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
}