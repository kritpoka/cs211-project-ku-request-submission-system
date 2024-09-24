package ku.cs.models.requests.types;

public class LateRegistration extends Request{
    private String reason;

    public LateRegistration(String firstName, String lastName, String studentId, String level, String phone, String faculty, String department, String advisor, String email, String date, String reason) {
        super(firstName, lastName, studentId, level, phone, faculty, department, advisor, email, date);
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }
}
