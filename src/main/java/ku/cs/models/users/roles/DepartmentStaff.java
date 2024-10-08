package ku.cs.models.users.roles;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.interfaces.Personnel;

public class DepartmentStaff extends User implements Personnel {
    private Faculty faculty;
    private Department department;

    public DepartmentStaff(String username, String password, String email, String firstName, String lastName, String profileImage, Long lastLogin, Boolean status, Faculty faculty, Department department) {
        super(username, password, email, firstName, lastName, UserRole.DEPARTMENT_STAFF,profileImage, lastLogin, status);
        this.faculty = faculty;
        this.department = department;
    }

    @Override
    public Faculty getFaculty() {
        return faculty;
    }

    @Override
    public Department getDepartment() {
        return department;
    }

    @Override
    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public void setDepartment(Department department) {
        this.department = department;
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
}
