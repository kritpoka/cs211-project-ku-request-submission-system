package ku.cs.models.requests;

import ku.cs.models.requests.courses.Course;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.LeaveOfAbsence;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Utils;
import ku.cs.services.Validator;
import ku.cs.services.datasources.requests.LeaveOfAbsenceListDatasource;

import java.util.ArrayList;
import java.util.UUID;

public class LeaveOfAbsenceList {
    private ArrayList<LeaveOfAbsence> requests;
    private LeaveOfAbsenceListDatasource datasource;

    private UserList userList;
    private Validator validator = new Validator();

    public LeaveOfAbsenceList() {
        datasource = new LeaveOfAbsenceListDatasource(
                "data/requests",
                "leave-of-absence-list.csv"
        );
        requests = datasource.read();
    }

    public void save() {
        datasource.write(requests);
    }

    public ArrayList<LeaveOfAbsence> getRequests() {
        return requests;
    }

    public LeaveOfAbsence createRequest(Integer academicLevel, String phoneNumber, String reason, String address, int amountOfAbsence, int fromSemester, int fromAcademicYear, int toSemester, int toAcademicYear, int atSemester, int atAcademicYear, ArrayList<Course> courses, String username) {
        userList = new UserList();

        Student student = (Student)userList.findByUsername(username);
        String requestId = UUID.randomUUID().toString();
        Long timestamp = Utils.getTimestampNow();

        if (student == null)
            throw new IllegalArgumentException("ไม่พบข้อมูลนิสิตในระบบ");

        if (academicLevel < 0 || academicLevel > 4)
            throw new IllegalArgumentException("ชั้นปีต้องเป็นเลข 1-4 เท่านั้น");

        if (phoneNumber.length() != 10 || !validator.isNumber(phoneNumber))
            throw new IllegalArgumentException("รูปแบบเบอร์มือถือไม่ถูกต้อง (10 หลัก)");

        if (address.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกที่อยู่");

        if (reason.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกเหตุผล");

        LeaveOfAbsence request = new LeaveOfAbsence(
                requestId,
                RequestStatus.NEW_REQUEST,
                RequestStatusDetail.PENDING_TO_ADVISOR,
                null,
                student,
                academicLevel,
                phoneNumber,
                reason,
                student.getAdvisor(),
                null,
                "data/requests/attach-files/" + requestId + ".pdf",
                timestamp,
                timestamp,
                address,
                amountOfAbsence,
                fromSemester,
                fromAcademicYear,
                toSemester,
                toAcademicYear,
                atSemester,
                atAcademicYear,
                courses
        );
        requests.add(request);
        save();

        return request;
    }
}
