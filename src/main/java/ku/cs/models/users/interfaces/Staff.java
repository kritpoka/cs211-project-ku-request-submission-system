package ku.cs.models.users.interfaces;


import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;

public interface Staff {
    Faculty getFaculty();
    Department getDepartment();

    void setFaculty(Faculty faculty);
    void setDepartment(Department department);

    boolean isFaculty(Faculty faculty);
    boolean isDepartment(Department department);
}
