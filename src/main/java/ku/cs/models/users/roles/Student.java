package ku.cs.models.users.roles;

import ku.cs.models.users.types.Role;

public class Student extends User {
    private String studentId;
    private String facultyCode;
    private String departmentCode;

    public Student(String username, String password, String email, String firstName, String lastName, String profileImage, Long lastLogin, Boolean status, String studentId, String facultyCode, String departmentCode) {
        super(username, password, email, firstName, lastName, Role.STUDENT, profileImage, lastLogin, status);

        this.studentId = studentId;
        this.facultyCode = facultyCode;
        this.departmentCode = departmentCode;
    }

    public boolean isId(String id) {
        return this.studentId.equals(id);
    }

    public boolean isIdContain(String id) {
        return this.studentId.contains(id);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFacultyCode() {
        return facultyCode;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public void setFacultyCode(String facultyCode) {
        this.facultyCode = facultyCode;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
}
