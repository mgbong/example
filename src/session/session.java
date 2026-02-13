package session;

public class session {
    private static session instance;
    
    private int userId;
    private String name;
    private String username;
    private String email;
    private String status;
    private String userType;
    
    // Private constructor to prevent instantiation
    private session() {
        this.userId = -1;
        this.name = "";
        this.username = "";
        this.email = "";
        this.status = "inactive";
        this.userType = "";
    }
    
    /**
     * Get singleton instance of Session
     * @return Session instance
     */
    public static session getInstance() {
        if (instance == null) {
            instance = new session();
        }
        return instance;
    }
    
    /**
     * Initialize session with user data
     * @param userId User ID
     * @param name User's full name
     * @param username User's username
     * @param email User's email
     * @param status User's account status
     * @param userType User type (admin/customer)
     */
    public void setSession(int userId, String name, String username, String email, String status, String userType) {
        this.userId = userId;
        this.name = name;
        this.username = username;
        this.email = email;
        this.status = status;
        this.userType = userType;
    }
    
    /**
     * Clear session data (logout)
     */
    public void clearSession() {
        this.userId = -1;
        this.name = "";
        this.username = "";
        this.email = "";
        this.status = "inactive";
        this.userType = "";
    }
    
    /**
     * Check if user is logged in
     * @return true if session is active
     */
    public boolean isLoggedIn() {
        return userId != -1 && status.equals("active");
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
    
    // Setters
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void setUserType(String userType) {
        this.userType = userType;
    }
    
    /**
     * Get session info as string
     * @return Session information
     */
    @Override
    public String toString() {
        return "Session{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", status='" + status + '\'' +
                ", userType='" + userType + '\'' +
                '}';
    }
}