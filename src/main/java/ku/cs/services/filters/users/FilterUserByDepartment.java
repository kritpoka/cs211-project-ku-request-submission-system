package ku.cs.services.filters.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.users.interfaces.Personnel;

import java.util.function.Predicate;

public class FilterUserByDepartment implements Predicate<Object> {
    private Department department;

    public FilterUserByDepartment(Department department) {
        this.department = department;
    }

    @Override
    public boolean test(Object object) {
        Personnel user = (Personnel) object;
        return user.isDepartment(department);
    }
}
