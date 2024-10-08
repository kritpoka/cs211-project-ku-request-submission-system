package ku.cs.models.users.roles;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.enums.UserRole;

public class Student extends User {
    private String studentId;
    private Faculty faculty;
    private Department department;
    private Advisor advisor;

    public Student(String username, String password, String email, String firstName, String lastName, String profileImage, Long lastLogin, Boolean status, String studentId, Faculty faculty, Department department, Advisor advisor) {
        super(username, password, email, firstName, lastName, UserRole.STUDENT, profileImage, lastLogin, status);
        this.studentId = studentId;
        this.faculty = faculty;
        this.department = department;
        this.advisor = advisor;
    }

    public boolean isId(String id) {
        return this.studentId.equals(id);
    }

    public String getStudentId() {
        return studentId;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public Department getDepartment() {
        return department;
    }

    public Advisor getAdvisor() {
        return advisor;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public void setAdvisor(Advisor advisor) {
        this.advisor = advisor;
    }

    public boolean isFaculty(Faculty faculty) {
        return this.faculty
                .getCode()
                .equals(faculty.getCode());
    }

    public boolean isDepartment(Department department) {
        return this.department
                .getCode()
                .equals(department.getCode());
    }
    public boolean isAdvisor(Advisor advisor) {
        return this.advisor.equals(advisor);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student other))
            return false;

        return this.studentId.equals(other.getStudentId());
    }
}
