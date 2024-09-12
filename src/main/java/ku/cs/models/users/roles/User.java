package ku.cs.models.users.roles;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class User {
    private final String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    private String profileImage;
    private String lastLogin;
    private Boolean isBanned;

    public User(String username, String password, String email, String firstName, String lastName, String profileImage, String lastLogin, Boolean isBanned) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;

        // default profile image
        if (!profileImage.isEmpty())
            this.profileImage = profileImage;
        else
            this.profileImage = "data/users/images/default-profile.png";

        this.lastLogin = lastLogin;
        this.isBanned = isBanned;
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

    public String getLastLogin() {
        return lastLogin;
    }

    public Boolean getIsBanned() {
        return isBanned;
    }

    public boolean isUsername(String username) {
        return this.username.equals(username);
    }

    public boolean isUsernameContains(String username) {
        return this.username.contains(username);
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

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public void setLastLogin(String lastLogin) {
        this.lastLogin = lastLogin;
    }

    public void setIsBanned(Boolean isBanned) {
        this.isBanned = isBanned;
    }

    public void setFirstName(String firstName) { this.firstName = firstName; }

    public void setLastName(String lastName) { this.lastName = lastName; }

    public void setEmail(String email) { this.email = email; }
}