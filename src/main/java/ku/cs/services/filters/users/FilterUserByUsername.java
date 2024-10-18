package ku.cs.services.filters.users;

import ku.cs.models.users.roles.User;

import java.util.function.Predicate;

public class FilterUserByUsername implements Predicate<Object> {
    private String keyword;
    private boolean contains;

    public FilterUserByUsername(String keyword) {
        this.keyword = keyword;
        this.contains = false;
    }

    public FilterUserByUsername(String keyword, boolean contains) {
        this.keyword = keyword;
        this.contains = contains;
    }

    @Override
    public boolean test(Object object) {
        User user = (User) object;

        return contains ?
                user.getUsername().contains(keyword) :
                user.isUsername(keyword);
    }
}
