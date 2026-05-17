package Builder;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

/**
 * Builder class for constructing HTTP requests
 * Uses fluent API pattern to build requests with method chaining
 * 
 * Example:
 * new RequestBuilder()
 *     .contentType("application/json")
 *     .body(request)
 *     .post()
 *     .endpoint("/booking")
 *     .send()
 *     .statusCode(200);
 */
public class RequestBuilder {
    private RequestSpecification requestSpec;
    private String endpoint;
    private Object requestBody;
    private HTTPMethod httpMethod;

    public enum HTTPMethod {
        GET, POST, PUT, DELETE, PATCH
    }

    /**
     * Initialize RequestBuilder with default RestAssured configuration
     */
    public RequestBuilder() {
        this.requestSpec = given();
    }

    /**
     * Set the endpoint for the request
     * @param endpoint the API endpoint path
     * @return this RequestBuilder for method chaining
     * @throws IllegalArgumentException if endpoint is null or empty
     */
    public RequestBuilder endpoint(String endpoint) {
        if (endpoint == null || endpoint.isEmpty()) {
            throw new IllegalArgumentException("Endpoint cannot be null or empty");
        }
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Set the request body
     * @param requestBody the request body object
     * @return this RequestBuilder for method chaining
     */
    public RequestBuilder body(Object requestBody) {
        this.requestBody = requestBody;
        this.requestSpec.body(requestBody);
        return this;
    }

    /**
     * Add a header to the request
     * @param headerName the header name
     * @param headerValue the header value
     * @return this RequestBuilder for method chaining
     * @throws IllegalArgumentException if header name is null or empty
     */
    public RequestBuilder header(String headerName, String headerValue) {
        if (headerName == null || headerName.isEmpty()) {
            throw new IllegalArgumentException("Header name cannot be null or empty");
        }
        this.requestSpec.header(headerName, headerValue);
        return this;
    }

    /**
     * Add Content-Type header
     * @param contentType the content type value
     * @return this RequestBuilder for method chaining
     * @throws IllegalArgumentException if contentType is null or empty
     */
    public RequestBuilder contentType(String contentType) {
        if (contentType == null || contentType.isEmpty()) {
            throw new IllegalArgumentException("Content type cannot be null or empty");
        }
        this.requestSpec.contentType(contentType);
        return this;
    }

    /**
     * Add Accept header
     * @param acceptType the accept type value
     * @return this RequestBuilder for method chaining
     * @throws IllegalArgumentException if acceptType is null or empty
     */
    public RequestBuilder accept(String acceptType) {
        if (acceptType == null || acceptType.isEmpty()) {
            throw new IllegalArgumentException("Accept type cannot be null or empty");
        }
        this.requestSpec.accept(acceptType);
        return this;
    }

    /**
     * Add Authorization header
     * @param authValue the authorization value
     * @return this RequestBuilder for method chaining
     * @throws IllegalArgumentException if authValue is null or empty
     */
    public RequestBuilder authorization(String authValue) {
        if (authValue == null || authValue.isEmpty()) {
            throw new IllegalArgumentException("Authorization value cannot be null or empty");
        }
        this.requestSpec.header("Authorization", authValue);
        return this;
    }

    /**
     * Add Cookie header
     * @param cookieValue the cookie value
     * @return this RequestBuilder for method chaining
     * @throws IllegalArgumentException if cookieValue is null or empty
     */
    public RequestBuilder cookie(String cookieValue) {
        if (cookieValue == null || cookieValue.isEmpty()) {
            throw new IllegalArgumentException("Cookie value cannot be null or empty");
        }
        this.requestSpec.header("Cookie", cookieValue);
        return this;
    }

    /**
     * Set the HTTP method to GET
     * @return this RequestBuilder for method chaining
     */
    public RequestBuilder get() {
        this.httpMethod = HTTPMethod.GET;
        return this;
    }

    /**
     * Set the HTTP method to POST
     * @return this RequestBuilder for method chaining
     */
    public RequestBuilder post() {
        this.httpMethod = HTTPMethod.POST;
        return this;
    }

    /**
     * Set the HTTP method to PUT
     * @return this RequestBuilder for method chaining
     */
    public RequestBuilder put() {
        this.httpMethod = HTTPMethod.PUT;
        return this;
    }

    /**
     * Set the HTTP method to DELETE
     * @return this RequestBuilder for method chaining
     */
    public RequestBuilder delete() {
        this.httpMethod = HTTPMethod.DELETE;
        return this;
    }

    /**
     * Set the HTTP method to PATCH
     * @return this RequestBuilder for method chaining
     */
    public RequestBuilder patch() {
        this.httpMethod = HTTPMethod.PATCH;
        return this;
    }

    /**
     * Execute the request and return the Response object
     * @return Response object
     * @throws IllegalArgumentException if endpoint or HTTP method is not set
     */
    public Response execute() {
        if (endpoint == null || endpoint.isEmpty()) {
            throw new IllegalArgumentException("Endpoint must be set before executing the request");
        }
        if (httpMethod == null) {
            throw new IllegalArgumentException("HTTP method must be set before executing the request");
        }

        switch (httpMethod) {
            case GET:
                return requestSpec.when().get(endpoint);
            case POST:
                return requestSpec.when().post(endpoint);
            case PUT:
                return requestSpec.when().put(endpoint);
            case DELETE:
                return requestSpec.when().delete(endpoint);
            case PATCH:
                return requestSpec.when().patch(endpoint);
            default:
                throw new IllegalArgumentException("Unsupported HTTP method: " + httpMethod);
        }
    }

    /**
     * Execute the request and return a ResponseValidator for chaining validations
     */
    public ResponseValidator send() {
        Response response = execute();
        return new ResponseValidator(response);
    }
}

