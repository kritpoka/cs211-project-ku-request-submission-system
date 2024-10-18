package ku.cs.services.filters.users;

import ku.cs.models.users.roles.Student;
import java.util.function.Predicate;

public class FilterStudentByAdvisor implements Predicate<Object> {
    public enum Type {
        ALL,
        NO_ADVISOR
    }

    private Type type;

    public FilterStudentByAdvisor(Type type) {
        this.type = type;
    }

    @Override
    public boolean test(Object object) {
        if (!(object instanceof Student student))
            return false;

        return switch (type) {
            case ALL -> true;
            case NO_ADVISOR -> (student.getAdvisor() == null);
        };
    }
}
