package ku.cs.services.filters.users;

import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;

import java.util.function.Predicate;

public class FilterUserByAdvisorCode implements Predicate<Object> {
    private String keyword;
    private boolean contains;

    public FilterUserByAdvisorCode(String keyword) {
        this.keyword = keyword;
        this.contains = false;
    }

    public FilterUserByAdvisorCode(String keyword, boolean contains) {
        this.keyword = keyword;
        this.contains = contains;
    }

    @Override
    public boolean test(Object object) {
        if (!(object instanceof Student student))
            return false;

        Advisor advisor = student.getAdvisor();
        if (advisor == null)
            return false;

        return contains ?
                advisor.getAdvisorCode().contains(keyword) :
                advisor.isAdvisorCode(keyword);
    }
}
