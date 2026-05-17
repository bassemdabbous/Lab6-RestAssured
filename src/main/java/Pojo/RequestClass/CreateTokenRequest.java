package Pojo.RequestClass;

/**
 * POJO class for CreateToken API request
 * Contains username and password for authentication
 */
public class CreateTokenRequest {
    private String username;
    private String password;

    /**
     * Default constructor for Jackson deserialization
     */
    public CreateTokenRequest() {
    }

    // ...existing code...
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
