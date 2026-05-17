package Builder;

import io.restassured.response.Response;

/**
 * ResponseValidator class for validating and extracting HTTP responses
 * Uses fluent API pattern to validate responses with method chaining
 * 
 * Example:
 * new ResponseValidator(response)
 *     .statusCode(200)
 *     .extractAs(BookingResponse.class);
 */
public class ResponseValidator {
    private Response response;

    /**
     * Initialize ResponseValidator with a Response object
     *
     * @param response the HTTP response to validate
     * @throws IllegalArgumentException if response is null
     */
    public ResponseValidator(Response response) {
        if (response == null) {
            throw new IllegalArgumentException("Response object cannot be null");
        }
        this.response = response;
    }

    /**
     * Verify the status code of the response
     *
     * @param expectedStatusCode the expected HTTP status code
     * @return this ResponseValidator for method chaining
     */
    public ResponseValidator statusCode(int expectedStatusCode) {
        response.then().log().all().statusCode(expectedStatusCode);
        return this;
    }

    /**
     * Extract the response body as a specified class
     *
     * @param responseClass the class to deserialize the response into
     * @param <T> the type of the response class
     * @return the deserialized response object
     * @throws IllegalArgumentException if responseClass is null
     */
    public <T> T extractAs(Class<T> responseClass) {
        if (responseClass == null) {
            throw new IllegalArgumentException("Response class cannot be null");
        }
        return response.as(responseClass);
    }

    /**
     * Get the raw Response object for advanced operations
     *
     * @return the RestAssured Response object
     */
    public Response getResponse() {
        return response;
    }

    /**
     * Extract a specific field from the JSON response body
     *
     * @param path the JSONPath of the field
     * @return the value of the field
     * @throws IllegalArgumentException if path is null or empty
     */
    public Object extract(String path) {
        if (path == null || path.isEmpty()) {
            throw new IllegalArgumentException("Path cannot be null or empty");
        }
        return response.jsonPath().get(path);
    }

    /**
     * Extract a specific field as a string
     *
     * @param path the JSONPath of the field
     * @return the string value of the field
     * @throws IllegalArgumentException if path is null or empty
     */
    public String extractAsString(String path) {
        if (path == null || path.isEmpty()) {
            throw new IllegalArgumentException("Path cannot be null or empty");
        }
        return response.jsonPath().getString(path);
    }

    /**
     * Extract a specific field as an integer
     *
     * @param path the JSONPath of the field
     * @return the integer value of the field
     * @throws IllegalArgumentException if path is null or empty
     */
    public Integer extractAsInteger(String path) {
        if (path == null || path.isEmpty()) {
            throw new IllegalArgumentException("Path cannot be null or empty");
        }
        return response.jsonPath().getInt(path);
    }

    /**
     * Extract a specific field as a boolean
     *
     * @param path the JSONPath of the field
     * @return the boolean value of the field
     * @throws IllegalArgumentException if path is null or empty
     */
    public Boolean extractAsBoolean(String path) {
        if (path == null || path.isEmpty()) {
            throw new IllegalArgumentException("Path cannot be null or empty");
        }
        return response.jsonPath().getBoolean(path);
    }

    /**
     * Get the entire response body as a string
     *
     * @return the response body as string
     */
    public String getBody() {
        return response.getBody().asString();
    }

    /**
     * Get the HTTP status code of the response
     *
     * @return the status code
     */
    public int getStatusCode() {
        return response.getStatusCode();
    }
}

