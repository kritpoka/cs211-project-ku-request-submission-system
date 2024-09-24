package ku.cs.models.requests.types;

import java.util.ArrayList;

public class LeaveAbsence extends Request{
    private String reason;
    private String semesterNumber;
    private String fromSemester;
    private String fromAcademicYear;
    private String toSemester;
    private String toAcademicYear;
    private String presentSemesterRegister;
    private String presentAcademicYearRegister;

    private ArrayList<CourseTeacherPair> courseTeacherPairs;

    public LeaveAbsence(String firstName, String lastName, String studentId, String level, String phone, String faculty, String department, String advisor, String email, String date, String reason, String semesterNumber, String fromSemester, String fromAcademicYear, String toSemester, String toAcademicYear, String presentSemesterRegister, String presentAcademicYearRegister, ArrayList<CourseTeacherPair> courseTeacherPairs) {
        super(firstName, lastName, studentId, level, phone, faculty, department, advisor, email, date);
        this.reason = reason;
        this.semesterNumber = semesterNumber;
        this.fromSemester = fromSemester;
        this.fromAcademicYear = fromAcademicYear;
        this.toSemester = toSemester;
        this.toAcademicYear = toAcademicYear;
        this.presentSemesterRegister = presentSemesterRegister;
        this.presentAcademicYearRegister = presentAcademicYearRegister;

        this.courseTeacherPairs = new ArrayList<>();
    }

    public String getReason() { return reason; }

    public String getSemesterNumber() { return semesterNumber; }

    public String getFromSemester() { return fromSemester; }

    public String getFromAcademicYear() { return fromAcademicYear; }

    public String getToSemester() { return toSemester; }

    public String getToAcademicYear() { return toAcademicYear; }

    public String getPresentSemesterRegister() { return presentSemesterRegister; }

    public String getPresentAcademicYearRegister() { return presentAcademicYearRegister; }

    public ArrayList<CourseTeacherPair> getCourseTeacherPairs() { return courseTeacherPairs; }

    public void addCourseTeacherPair(String courseCode, String teacherName) {
        this.courseTeacherPairs.add(new CourseTeacherPair(courseCode, teacherName));
    }
}
