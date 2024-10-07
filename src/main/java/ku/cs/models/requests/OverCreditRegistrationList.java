package ku.cs.models.requests;

import ku.cs.models.requests.enums.RequestStatus;
import ku.cs.models.requests.enums.RequestStatusDetail;
import ku.cs.models.requests.types.LateRegistration;
import ku.cs.models.requests.types.OverCreditRegistration;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Utils;
import ku.cs.services.Validator;
import ku.cs.services.datasources.requests.LateRegistrationListDatasource;
import ku.cs.services.datasources.requests.OverCreditRegistrationListDatasource;

import java.util.ArrayList;
import java.util.UUID;

public class OverCreditRegistrationList {
    private ArrayList<OverCreditRegistration> requests;
    private OverCreditRegistrationListDatasource datasource;

    private UserList userList;
    private Validator validator = new Validator();

    public OverCreditRegistrationList() {
        datasource = new OverCreditRegistrationListDatasource(
                "data/requests",
                "over-credit-registration-list.csv"
        );
        requests = datasource.read();
    }

    public void save() {
        datasource.write(requests);
    }

    public OverCreditRegistration createRequest(int academicLevel, String phoneNumber, String reason, String email, int semester, int academicYear, int fromCredit, int toCredit, String username) {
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

        OverCreditRegistration request = new OverCreditRegistration(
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
                email,
                semester,
                academicYear,
                fromCredit,
                toCredit
        );

        requests.add(request);
        save();

        return request;
    }

    public ArrayList<OverCreditRegistration> getRequests() {
        return requests;
    }
}
