package ku.cs.models.users.roles;

import ku.cs.models.users.types.Role;

public class Admin extends User {
    public Admin(String username, String password, String email, String firstName, String lastName, String profileImage, String lastLogin, Boolean status) {
        super(username, password, email, firstName, lastName, Role.ADMIN, profileImage, lastLogin, status);
    }
}
