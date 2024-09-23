package ku.cs.models.users.roles;

import ku.cs.models.users.types.Role;
import ku.cs.models.users.types.Staff;

public class DepartmentStaff extends User implements Staff {
    private String facultyCode;
    private String departmentCode;

    public DepartmentStaff(String username, String password, String email, String firstName, String lastName, String profileImage, String lastLogin, Boolean status, String facultyCode, String departmentCode) {
        super(username, password, email, firstName, lastName, Role.DEPARTMENT_STAFF, profileImage, lastLogin, status);

        this.facultyCode = facultyCode;
        this.departmentCode = departmentCode;
    }

    @Override
    public String getFacultyCode() {
        return facultyCode;
    }

    @Override
    public String getDepartmentCode() {
        return departmentCode;
    }

    public boolean isFacultyCode(String facultyCode) {
        return this.facultyCode.equals(facultyCode);
    }

    public boolean isDepartmentCode(String departmentCode) {
        return this.departmentCode.equals(departmentCode);
    }

    public void setFacultyCode(String facultyCode) {
        this.facultyCode = facultyCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
