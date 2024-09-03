package ku.cs.models.users.roles;

public class Admin extends User {
    public Admin(String username, String password, String email, String firstName, String lastName, String lastLogin, Boolean isSuspended) {
        super(username, password, email, firstName, lastName, lastLogin, isSuspended);
    }
}
