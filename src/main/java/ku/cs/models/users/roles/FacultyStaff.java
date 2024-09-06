package ku.cs.models.users.roles;

public class FacultyStaff extends User {
    private String facultyCode;

    public FacultyStaff(String username, String password, String email, String firstName, String lastName, String profileImage, String lastLogin, Boolean isBanned, String facultyCode) {
        super(username, password, email, firstName, lastName, profileImage, lastLogin, isBanned);

        this.facultyCode = facultyCode;
    }

    public String getFacultyCode() {
        return facultyCode;
    }

    public void setFacultyCode(String facultyCode) {
        this.facultyCode = facultyCode;
    }
}
