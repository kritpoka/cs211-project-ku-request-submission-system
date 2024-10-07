package ku.cs.models.requests;

import ku.cs.models.requests.courses.Course;
import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.LateRegistration;
import ku.cs.models.requests.types.LeaveOfAbsence;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Utils;
import ku.cs.services.Validator;
import ku.cs.services.datasources.requests.LateRegistrationListDatasource;

import java.util.ArrayList;
import java.util.UUID;

public class LateRegistrationList {
    private ArrayList<LateRegistration> requests;
    private LateRegistrationListDatasource datasource;

    private UserList userList;
    private Validator validator = new Validator();


    public LateRegistrationList() {
        datasource = new LateRegistrationListDatasource(
                "data/requests",
                "late-registration-list.csv"
        );
        requests = datasource.read();
    }

    public void save() {
        datasource.write(requests);
    }

    public ArrayList<LateRegistration> getRequests() {
        return requests;
    }

    public LateRegistration createRequest(int academicLevel, String phoneNumber, String reason, String email, String username) {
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

        if (email.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกอีเมล");

        if (reason.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกเหตุผล");

        if (!validator.isEmail(email))
            throw new IllegalArgumentException("รูปแบบอีเมลไม่ถูกต้อง");

        LateRegistration request = new LateRegistration(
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
                email
        );

        requests.add(request);
        save();

        return request;
    }
}
