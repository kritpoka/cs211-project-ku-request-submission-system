package ku.cs.services.filters.users;

import ku.cs.models.users.roles.Student;

import java.util.function.Predicate;

public class FilterUserByStudentId implements Predicate<Object> {
    private String keyword;
    private boolean contains;

    public FilterUserByStudentId(String keyword) {
        this.keyword = keyword;
        this.contains = false;
    }

    public FilterUserByStudentId(String keyword, boolean contains) {
        this.keyword = keyword;
        this.contains = contains;
    }

    @Override
    public boolean test(Object object) {
        if (!(object instanceof Student student))
            return false;

        return contains ?
                student.getStudentId().contains(keyword) :
                student.isId(keyword);
    }
}
