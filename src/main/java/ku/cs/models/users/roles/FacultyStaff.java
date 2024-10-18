package ku.cs.models.users.roles;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.interfaces.Personnel;

public class FacultyStaff extends User implements Personnel {
    private Faculty faculty;

    public FacultyStaff(String username, String password, String email, String firstName, String lastName, String profileImage, Long lastLogin, Boolean status, Faculty faculty) {
        super(username, password, email, firstName, lastName, UserRole.FACULTY_STAFF, profileImage, lastLogin, status);
        this.faculty = faculty;
    }

    @Override
    public Faculty getFaculty() {
        return faculty;
    }

    @Override
    public Department getDepartment() {
        return null;
    }

    @Override
    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public void setDepartment(Department department) {
        // no actions
    }

    @Override
    public boolean isFaculty(Faculty faculty) {
        return this.faculty
                .getCode()
                .equals(faculty.getCode());
    }

    @Override
    public boolean isDepartment(Department department) {
        return false;
    }
}
