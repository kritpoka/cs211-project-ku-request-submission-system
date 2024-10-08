package ku.cs.services.filters.users;

import ku.cs.models.users.roles.User;

import java.util.function.Predicate;

public class FilterUserByLoggedIn implements Predicate<Object> {
    @Override
    public boolean test(Object object) {
        User user = (User) object;
        return user.isLoggedIn();
    }
}
