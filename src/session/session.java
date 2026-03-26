package session;

public class session {

    private static session instance;

    private int userId;
    private String name;
    private String username;
    private String email;
    private String status;
    private String userType;

    // Private constructor
    private session() {
        clearSession();
    }

    // Singleton instance
    public static session getInstance() {
        if (instance == null) {
            instance = new session();
        }
        return instance;
    }

    // Set session after successful login
    public void setSession(int userId, String name, String username,
            String email, String status, String userType) {

        this.userId = userId;
        this.name = name != null ? name.trim() : "";
        this.username = username != null ? username.trim() : "";
        this.email = email != null ? email.trim() : "";
        this.status = status != null ? status.trim() : "inactive";
        this.userType = userType != null ? userType.trim() : "";
    }

    // Clear session (logout)
    public void clearSession() {
        this.userId = -1;
        this.name = "";
        this.username = "";
        this.email = "";
        this.status = "inactive";
        this.userType = "";
    }

    // Check login safely
    public boolean isLoggedIn() {
        return userId != -1
                && status != null
                && status.trim().equalsIgnoreCase("active");
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getStatus() {
        return status;
    }

    public String getUserType() {
        return userType;
    }

    // Setters (for updating profile without full re-login)
    public void setName(String name) {
        this.name = name != null ? name.trim() : "";
    }

    public void setUsername(String username) {
        this.username = username != null ? username.trim() : "";
    }

    public void setEmail(String email) {
        this.email = email != null ? email.trim() : "";
    }

    @Override
    public String toString() {
        return "Session{" + "userId=" + userId + ", name='" + name + '\''
                + ", username='" + username + '\'' + ", email='" + email + '\''
                + ", status='" + status + '\'' + ", userType='" + userType + '\'' + '}';
    }
    private String profileImagePath = null;

    public String getProfileImagePath() {
        return profileImagePath;
    }

    public void setProfileImagePath(String path) {
        this.profileImagePath = path;
    }

    public void logout() {
        clearSession();
    }
}
