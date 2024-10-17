package ku.cs.services.filters.users;

import ku.cs.models.users.roles.User;

import java.util.function.Predicate;

public class FilterUserByExceptUsername implements Predicate<Object> {
    private final String username;

    public FilterUserByExceptUsername(String username) {
        this.username = username;
    }

    @Override
    public boolean test(Object object) {
        User user = (User) object;

        return !user.isUsername(username);
    }
}
