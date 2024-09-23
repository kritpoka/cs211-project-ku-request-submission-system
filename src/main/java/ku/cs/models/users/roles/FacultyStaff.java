package ku.cs.models.users.roles;

import ku.cs.models.users.types.Role;
import ku.cs.models.users.types.Staff;

public class FacultyStaff extends User implements Staff {
    private String facultyCode;

    public FacultyStaff(String username, String password, String email, String firstName, String lastName, String profileImage, String lastLogin, Boolean status, String facultyCode) {
        super(username, password, email, firstName, lastName, Role.FACULTY_STAFF, profileImage, lastLogin, status);

        this.facultyCode = facultyCode;
    }

    @Override
    public String getFacultyCode() {
        return facultyCode;
    }

    @Override
    public String getDepartmentCode() {
        return null;
    }

    public boolean isFacultyCode(String facultyCode) {
        return this.facultyCode.equals(facultyCode);
    }

    public void setFacultyCode(String facultyCode) {
        this.facultyCode = facultyCode;
    }
}
