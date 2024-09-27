package ku.cs.models.users.roles;

import ku.cs.models.users.enums.UserRole;

public class Admin extends User {
    public Admin(String username, String password, String email, String firstName, String lastName, String profileImage, Long lastLogin, Boolean status) {
        super(username, password, email, firstName, lastName, UserRole.ADMIN, profileImage, lastLogin, status);
    }
}
