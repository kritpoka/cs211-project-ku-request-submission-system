package ku.cs.models.users.roles;

import at.favre.lib.crypto.bcrypt.BCrypt;
import ku.cs.models.users.types.Role;
import ku.cs.services.Utils;

public class User {
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    private Role role;
    private String profileImage;
    private Long lastLogin;
    private Boolean status;

    public User(String username, String password, String email, String firstName, String lastName, Role role, String profileImage, Long lastLogin, Boolean status) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;

        // default profile image
        if (!profileImage.isEmpty())
            this.profileImage = profileImage;
        else
            this.profileImage = "data/users/images/default-profile.png";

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

    public Role getRole() {
        return role;
    }

    public String getRoleLabel() {
        return Utils.getRoleLabel(this.role);
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = BCrypt.withDefaults().hashToString(12, password.toCharArray());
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

    public boolean isRole(Role role) {
        if (role == null)
            return true;

        return this.role == role;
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
