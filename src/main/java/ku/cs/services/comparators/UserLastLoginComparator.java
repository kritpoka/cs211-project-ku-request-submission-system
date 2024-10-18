package ku.cs.services.comparators;

import ku.cs.models.users.roles.User;

import java.util.Comparator;

public class UserLastLoginComparator implements Comparator<User> {
    @Override
    public int compare(User user, User other) {
        return other.getLastLogin().compareTo(user.getLastLogin());
    }
}
