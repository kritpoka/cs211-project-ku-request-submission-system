package ku.cs.models.users.interfaces;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;

public interface Personnel {
    public abstract Faculty getFaculty();
    public abstract Department getDepartment();
    public abstract void setFaculty(Faculty faculty);
    public abstract void setDepartment(Department department);
    public abstract boolean isFaculty(Faculty faculty);
    public abstract boolean isDepartment(Department department);
}
