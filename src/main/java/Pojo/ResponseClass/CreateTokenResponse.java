package Pojo.ResponseClass;

/**
 * POJO class for CreateToken API response
 * Contains the authentication token
 */
public class CreateTokenResponse {
    private String token;

    /**
     * Default constructor for Jackson deserialization
     */
    public CreateTokenResponse() {
    }

    // ...existing code...
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
