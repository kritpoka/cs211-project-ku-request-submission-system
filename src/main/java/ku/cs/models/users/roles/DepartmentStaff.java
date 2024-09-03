package ku.cs.models.users.roles;

public class DepartmentStaff extends User {
    private String facultyCode;
    private String departmentCode;

    public DepartmentStaff(String username, String password, String email, String firstName, String lastName, String lastLogin, Boolean isSuspended, String facultyCode, String departmentCode) {
        super(username, password, email, firstName, lastName, lastLogin, isSuspended);

        this.facultyCode = facultyCode;
        this.departmentCode = departmentCode;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public String getFacultyCode() {
        return facultyCode;
    }

    public void setFacultyCode(String facultyCode) {
        this.facultyCode = facultyCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
