import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

/**
 * Base class for all test cases
 * Sets up the base URI for RestAssured requests
 */
public class BaseClass {
    @BeforeMethod
    public void Setup(){
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }
}


