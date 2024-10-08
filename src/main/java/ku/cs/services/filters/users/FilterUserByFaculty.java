package ku.cs.services.filters.users;

import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.interfaces.Personnel;

import java.util.function.Predicate;

public class FilterUserByFaculty implements Predicate<Object> {
    private Faculty faculty;

    public FilterUserByFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    @Override
    public boolean test(Object object) {
        Personnel user = (Personnel) object;
        return user.isFaculty(faculty);
    }
}
