package ku.cs.services.filters.users;

import ku.cs.models.users.roles.Student;
import java.util.function.Predicate;

public class FilterStudentByAdvisor implements Predicate<Object> {
    private final boolean isNull;

    public FilterStudentByAdvisor(boolean isNull) {
        this.isNull = isNull;
    }

    @Override
    public boolean test(Object object) {
        if (!(object instanceof Student student))
            return false;

        return isNull == (student.getAdvisor() == null);
    }
}
