package ku.cs.services.filters.users;

import ku.cs.models.users.enums.UserRole;
import ku.cs.models.users.roles.User;

import java.util.Collection;
import java.util.function.Predicate;

public class FilterUserByRole implements Predicate<Object> {
    private final UserRole[] roles;

    public FilterUserByRole(UserRole ...roles) {
        this.roles = roles;
    }

    @Override
    public boolean test(Object object) {
        User user = (User) object;

        return user.isRole(roles);
    }
}
