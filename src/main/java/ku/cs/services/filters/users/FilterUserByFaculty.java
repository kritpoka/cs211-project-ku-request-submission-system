package ku.cs.services.filters.users;

import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.interfaces.Personnel;
import ku.cs.models.users.roles.Student;

import java.util.function.Predicate;

public class FilterUserByFaculty implements Predicate<Object> {
    private Faculty faculty;

    public FilterUserByFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public boolean test(Object object) {
        if (object instanceof Personnel)
            return ((Personnel) object).isFaculty(faculty);
        else if (object instanceof Student)
            return ((Student) object).isFaculty(faculty);

        return false;
    }
}
