package ku.cs.models.requests.forms;

import ku.cs.models.requests.enums.RequestDescription;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.users.roles.Approver;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

public class Request {
    // common
    private String id;
    private RequestStatus status;
    private RequestDescription description;
    private String rejectReason;

    // request data
    private Student student;
    private Integer academicYear;
    private String email;
    private String phoneNumber;
    private String reason;
    private Advisor advisor;

    private Approver facultyApprover;
    private Approver departmentApprover;

    private String facultyAttachFile;
    private String departmentAttachFile;

    private Long facultyApprovedAt;
    private Long departmentApprovedAt;
    private Long createdAt;
    private Long updatedAt;

    public Request(String id, RequestStatus status, RequestDescription description, String rejectReason, Student student, Integer academicYear, String email, String phoneNumber, String reason, Advisor advisor, Approver facultyApprover, Approver departmentApprover, String facultyAttachFile, String departmentAttachFile, Long facultyApprovedAt, Long departmentApprovedAt, Long createdAt, Long updatedAt) {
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
        this.facultyApprover = facultyApprover;
        this.departmentApprover = departmentApprover;
        this.facultyAttachFile = facultyAttachFile;
        this.departmentAttachFile = departmentAttachFile;
        this.facultyApprovedAt = facultyApprovedAt;
        this.departmentApprovedAt = departmentApprovedAt;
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

    public Approver getFacultyApprover() {
        return facultyApprover;
    }

    public Approver getDepartmentApprover() {
        return departmentApprover;
    }

    public String getFacultyAttachFile() {
        return facultyAttachFile;
    }

    public String getDepartmentAttachFile() {
        return departmentAttachFile;
    }

    public Long getFacultyApprovedAt() {
        return facultyApprovedAt;
    }

    public Long getDepartmentApprovedAt() {
        return departmentApprovedAt;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public Long getUpdatedAt() {
        return updatedAt;
    }
}