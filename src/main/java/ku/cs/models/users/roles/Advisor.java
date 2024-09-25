package ku.cs.models.users.roles;

import ku.cs.models.users.types.Role;
import ku.cs.models.users.types.Staff;

public class Advisor extends User implements Staff {
    private String advisorCode;
    private String facultyCode;
    private String departmentCode;

    public Advisor(String username, String password, String email, String firstName, String lastName, String profileImage, Long lastLogin, Boolean status, String advisorCode, String facultyCode, String departmentCode) {
        super(username, password, email, firstName, lastName, Role.ADVISOR, profileImage, lastLogin, status);

        this.advisorCode = advisorCode;
        this.facultyCode = facultyCode;
        this.departmentCode = departmentCode;
    }

    public String getAdvisorCode() {
        return advisorCode;
    }

    @Override
    public String getFacultyCode() {
        return facultyCode;
    }

    @Override
    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setAdvisorCode(String advisorCode) {
        this.advisorCode = advisorCode;
    }

    @Override
    public void setFacultyCode(String facultyCode) {
        this.facultyCode = facultyCode;
    }

    @Override
    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public boolean isAdvisorCode(String advisorCode) {
        return this.advisorCode.equals(advisorCode);
    }

    @Override
    public boolean isFacultyCode(String facultyCode) {
        return this.facultyCode.equals(facultyCode);
    }


    @Override
    public boolean isDepartmentCode(String departmentCode) {
        return this.departmentCode.equals(departmentCode);
    }
}
