package ku.cs.services.filters.users;

import ku.cs.models.users.roles.User;

import java.util.function.Predicate;

public class FilterUserByFullName implements Predicate<Object> {
    private String keyword;
    private boolean contains;

    public FilterUserByFullName(String keyword) {
        this.keyword = keyword;
        this.contains = false;
    }

    public FilterUserByFullName(String keyword, boolean contains) {
        this.keyword = keyword;
        this.contains = contains;
    }

    @Override
    public boolean test(Object object) {
        User user = (User) object;

        return contains ?
                user.getFullName().contains(keyword) :
                user.getFullName().equals(keyword);
    }
}
