package ku.cs.services.filters.faculties;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;

import java.util.function.Predicate;

public class FilterDepartmentByFaculty implements Predicate<Department> {
    private final Faculty faculty;

    public FilterDepartmentByFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public boolean test(Department department) {
        return department.isFacultyCode(faculty.getCode());
    }
}
