package ku.cs.services.filters.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.Student;
import ku.cs.models.users.roles.User;

import java.util.function.Predicate;

public class FilterUserByDepartment implements Predicate<Object> {
    private Department department;

    public FilterUserByDepartment(Department department) {
        this.department = department;
    }

    @Override
    public boolean test(Object object) {
        if (object instanceof Personnel)
            return ((Personnel) object).isDepartment(department);
        else if (object instanceof Student)
            return ((Student) object).isDepartment(department);

        return false;
    }
}
