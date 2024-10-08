package ku.cs.services.filters.requests;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.requests.types.Request;

import java.util.function.Predicate;

public class FilterRequestByDepartment implements Predicate<Object> {
    private final Department department;

    public FilterRequestByDepartment(Department department) {
        this.department = department;
    }

    @Override
    public boolean test(Object object) {
        Request request = (Request) object;

        return request
                .getStudent()
                .isDepartment(department);
    }
}
