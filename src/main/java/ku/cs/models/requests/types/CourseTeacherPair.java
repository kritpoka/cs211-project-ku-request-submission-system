package ku.cs.models.requests.types;

public class CourseTeacherPair {
    private String courseCode;
    private String teacherName;

    public CourseTeacherPair(String courseCode, String teacherName) {
        this.courseCode = courseCode;
        this.teacherName = teacherName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }
}
