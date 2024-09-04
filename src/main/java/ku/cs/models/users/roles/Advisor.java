package ku.cs.models.users.roles;

public class Advisor extends User {
    private String advisorCode;
    private String facultyCode;
    private String departmentCode;

    public Advisor(String username, String password, String email, String firstName, String lastName, String profileImage, String lastLogin, Boolean isBanned, String advisorCode, String facultyCode, String departmentCode) {
        super(username, password, email, firstName, lastName, profileImage, lastLogin, isBanned);

        this.advisorCode = advisorCode;
        this.facultyCode = facultyCode;
        this.departmentCode = departmentCode;
    }

    public String getAdvisorCode() {
        return advisorCode;
    }

    public String getFacultyCode() {
        return facultyCode;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setAdvisorCode(String advisorCode) {
        this.advisorCode = advisorCode;
    }

    public void setFacultyCode(String facultyCode) {
        this.facultyCode = facultyCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
