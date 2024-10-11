package ku.cs.models.requests.types;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.enums.RequestType;
import ku.cs.models.requests.logging.RequestApprovalHistory;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LeaveOfAbsence extends Request {
    private String address;
    private Integer leaveAmount;
    private Integer fromSemester;
    private Integer fromAcademicYear;
    private Integer toSemester;
    private Integer toAcademicYear;
    private Integer atSemester;
    private Integer atAcademicYear;
    private ArrayList<Course> courses;

    public LeaveOfAbsence(String id, RequestStatus status, RequestStatusDetail statusDetail, String rejectReason, Student student, Integer academicLevel, String phoneNumber, String reason, Advisor advisor, ArrayList<RequestApprovalHistory> histories, String attachFile, Long createdAt, Long updatedAt, String address, Integer leaveAmount, Integer fromSemester, Integer fromAcademicYear, Integer toSemester, Integer toAcademicYear, Integer atSemester, Integer atAcademicYear, ArrayList<Course> courses) {
        super(id, RequestType.LEAVE_OF_ABSENCE, status, statusDetail, rejectReason, student, academicLevel, phoneNumber, reason, advisor, histories, attachFile, createdAt, updatedAt);
        this.address = address;
        this.leaveAmount = leaveAmount;
        this.fromSemester = fromSemester;
        this.fromAcademicYear = fromAcademicYear;
        this.toSemester = toSemester;
        this.toAcademicYear = toAcademicYear;
        this.atSemester = atSemester;
        this.atAcademicYear = atAcademicYear;
        this.courses = courses;
    }

    public String getAddress() {
        return address;
    }

    public Integer getLeaveAmount() {
        return leaveAmount;
    }

    public Integer getFromSemester() {
        return fromSemester;
    }

    public Integer getFromAcademicYear() {
        return fromAcademicYear;
    }

    public Integer getToSemester() {
        return toSemester;
    }

    public Integer getToAcademicYear() {
        return toAcademicYear;
    }

    public Integer getAtSemester() {
        return atSemester;
    }

    public Integer getAtAcademicYear() {
        return atAcademicYear;
    }

    public List<Course> getCourses() {
        return courses
                .stream()
                .filter(Objects::nonNull)
                .toList();
    }
}
