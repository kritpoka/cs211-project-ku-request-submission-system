package ku.cs.models.users.roles;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class User {
    private final String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    private String lastLogin;
    private Boolean isSuspended;

    public User(String username, String password, String email, String firstName, String lastName, String lastLogin, Boolean isSuspended) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.lastLogin = lastLogin;
        this.isSuspended = isSuspended;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getLastLogin() {
        return lastLogin;
    }

    public Boolean getIsSuspended() {
        return isSuspended;
    }

    public boolean isUsername(String username) {
        return this.username.equals(username);
    }

    public void setPassword(String password) {
        this.password = BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    public boolean comparePassword(String password) {
        return BCrypt.verifyer().verify(password.toCharArray(), this.password).verified;
    }

    public boolean changePassword(String oldPassword, String newPassword) {
       if (this.comparePassword(oldPassword))
            return false;

       this.setPassword(newPassword);

       return true;
    }

    public void setLastLogin(String lastLogin) {
        this.lastLogin = lastLogin;
    }

    public void setIsSuspended(Boolean isSuspended) {
        this.isSuspended = isSuspended;
    }
}