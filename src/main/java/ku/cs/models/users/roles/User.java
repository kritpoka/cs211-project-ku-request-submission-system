package ku.cs.models.users.roles;

import at.favre.lib.crypto.bcrypt.BCrypt;
import ku.cs.models.users.enums.UserRole;
import ku.cs.services.Utils;

public class User {
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    private UserRole userRole;
    private String profileImage;
    private Long lastLogin;
    private Boolean status;

    public User(String username, String password, String email, String firstName, String lastName, UserRole userRole, String profileImage, Long lastLogin, Boolean status) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.userRole = userRole;
        this.profileImage = (profileImage == null ? "data/users/images/default-profile.png" : profileImage);
        this.lastLogin = lastLogin;
        this.status = status;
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

    public String getProfileImage() {
        return profileImage;
    }

    public Long getLastLogin() {
        return lastLogin;
    }

    public Boolean getStatus() {
        return status;
    }

    public UserRole getRole() {
        return userRole;
    }

    public String getRoleLabel() {
        return Utils.getRoleLabel(this.userRole);
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = Utils.hashPassword(password);
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }


    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public void setLastLogin(Long lastLogin) {
        this.lastLogin = lastLogin;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public boolean isRole(UserRole userRole) {
        if (userRole == null)
            return true;

        return this.userRole == userRole;
    }

    public boolean isUsername(String username) {
        return this.username.equals(username);
    }

    public boolean isUsernameContains(String username) {
        return this.username.contains(username);
    }

    public boolean isFullName(String fullName) {
        return this.getFullName().equals(fullName);
    }

    public boolean isEmail(String email) { return email.equals(this.email); }

    public boolean comparePassword(String password) {
        return BCrypt.verifyer().verify(password.toCharArray(), this.password).verified;
    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if (this.comparePassword(oldPassword))
            return false;

        this.setPassword(newPassword);

        return true;
    }
}
