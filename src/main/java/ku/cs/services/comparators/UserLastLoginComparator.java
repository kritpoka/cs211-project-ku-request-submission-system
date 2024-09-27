package ku.cs.services.comparators;

import ku.cs.models.users.roles.User;

import java.util.Comparator;

public class UserLastLoginComparator implements Comparator<Object> {
    @Override
    public int compare(Object o1, Object o2) {
        User user = (User) o1;
        User other = (User) o2;

        return (int)(other.getLastLogin() - user.getLastLogin());
    }
}
