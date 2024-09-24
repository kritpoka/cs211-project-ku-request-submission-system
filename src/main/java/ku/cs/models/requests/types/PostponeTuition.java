package ku.cs.models.requests.types;

public class PostponeTuition extends Request {
    private String semester;
    private String academicYear;
    private String reason;

    public PostponeTuition(String firstName, String lastName, String studentId, String level, String phone, String faculty, String department, String advisor, String email, String date, String semester, String academicYear, String reason) {
        super(firstName, lastName, studentId, level, phone, faculty, department, advisor, email, date);
        this.semester = semester;
        this.academicYear = academicYear;
        this.reason = reason;
    }

    public String getSemester() { return semester; }

    public String getAcademicYear() { return academicYear; }

    public String getReason() { return reason; }
}
