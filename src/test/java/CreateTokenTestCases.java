import EndPoints.ProjectEndPoints;
import Pojo.RequestClass.CreateTokenRequest;
import Builder.RequestBuilder;
import org.testng.annotations.Test;

/**
 * Test class for CreateToken (Authentication) API
 * Tests positive and negative scenarios for obtaining authentication tokens
 */
public class CreateTokenTestCases extends BaseClass{

    /**
     * Positive test: Verify login with valid credentials
     * Expected: Returns 200 status code
     */
    @Test
    public void Check_Login_Valid_Credentials_P(){

        CreateTokenRequest request = new CreateTokenRequest();
        request.setUsername("admin");
        request.setPassword("password123");

        new RequestBuilder()
                .contentType("application/json")
                .body(request)
                .post()
                .endpoint(ProjectEndPoints.Auth)
                .send()
                .statusCode(200);
    }

    /**
     * Negative test: Verify login with invalid credentials
     * Expected: Returns 200 status code (API returns error in response body)
     */
    @Test
    public void Check_Login_Invalid_Credentials_N(){
        CreateTokenRequest request = new CreateTokenRequest();
        request.setUsername("admin");
        request.setPassword("password12");

        new RequestBuilder()
                .contentType("application/json")
                .body(request)
                .post()
                .endpoint(ProjectEndPoints.Auth)
                .send()
                .statusCode(200);
    }

    /**
     * Placeholder test for testing alternative HTTP methods
     */
    @Test
    public void Check_Another_HTTPMethod_N(){

    }
}
