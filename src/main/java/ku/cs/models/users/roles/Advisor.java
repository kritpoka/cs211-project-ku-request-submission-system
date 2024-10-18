package ku.cs.models.users.roles;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.interfaces.Personnel;

public class Advisor extends User implements Personnel {
    private String advisorCode;
    private Faculty faculty;
    private Department department;

    public Advisor(String username, String password, String email, String firstName, String lastName, String profileImage, Long lastLogin, Boolean status, String advisorCode, Faculty faculty, Department department) {
        super(username, password, email, firstName, lastName, UserRole.ADVISOR, profileImage, lastLogin, status);
        this.advisorCode = advisorCode;
        this.faculty = faculty;
        this.department = department;
    }

    public String getAdvisorCode() {
        return advisorCode;
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public Department getDepartment() {
        return department;
    }

    public void setAdvisorCode(String advisorCode) {
        this.advisorCode = advisorCode;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public boolean isAdvisorCode(String advisorCode) {
        return this.advisorCode.equals(advisorCode);
    }

    @Override
    public boolean isFaculty(Faculty faculty) {
        return this.faculty
                .getCode()
                .equals(faculty.getCode());
    }

    @Override
    public boolean isDepartment(Department department) {
        return this.department
                .getCode()
                .equals(department.getCode());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Advisor other))
            return false;

        return this.advisorCode.equals(other.getAdvisorCode());
    }
}
