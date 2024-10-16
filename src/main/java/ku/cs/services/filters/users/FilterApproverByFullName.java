package ku.cs.services.filters.users;

import ku.cs.models.users.roles.Approver;
import ku.cs.models.users.roles.Student;

import java.util.function.Predicate;

public class FilterApproverByFullName implements Predicate<Approver> {
    private final String keyword;
    private final boolean contains;

    public FilterApproverByFullName(String keyword, boolean contains) {
        this.keyword = keyword;
        this.contains = contains;
    }

    public FilterApproverByFullName(String keyword) {
        this.keyword = keyword;
        this.contains = false;
    }

    @Override
    public boolean test(Approver approver) {
        return approver
                .getFullName()
                .contains(keyword.toLowerCase());
    }
}
