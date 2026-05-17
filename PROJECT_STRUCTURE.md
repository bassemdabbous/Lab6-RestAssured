# Lab6-RestAssured Project Structure

## Overview
This project is structured for API testing using RestAssured with a builder pattern for clean, maintainable test code.

## Directory Structure

### `src/main/java/`

#### `Builder/`
- **RequestBuilder.java**: Fluent API builder for constructing HTTP requests
  - Supports all HTTP methods (GET, POST, PUT, DELETE, PATCH)
  - Chainable methods for headers, body, endpoint, and HTTP method
  - Returns ResponseValidator via `send()` method

- **ResponseValidator.java**: Chainable response validation and extraction
  - Status code validation
  - Response deserialization to POJO
  - JSONPath-based field extraction

#### `Pojo/RequestClass/`
- **CreateTokenRequest.java**: POJO for authentication request
  - Fields: username, password

- **CreateBookingRequest.java**: POJO for booking creation request
  - Fields: firstname, lastname, totalprice, depositpaid, bookingdates, additionalneeds

- **UpdateBookingRequest.java**: POJO for booking update request
  - Same structure as CreateBookingRequest

#### `Pojo/ResponseClass/`
- **CreateTokenResponse.java**: POJO for authentication response
  - Fields: token

- **CreateBookingResponse.java**: POJO for booking creation response
  - Fields: bookingid, booking (nested)

- **UpdateBookingResponse.java**: POJO for booking update response
  - Fields: firstname, lastname, totalprice, depositpaid, bookingdates, additionalneeds

#### `Pojo/CommonClass/`
- **BookingDates.java**: Shared POJO for check-in/check-out dates
  - Fields: checkin, checkout

#### `EndPoints/`
- **ProjectEndPoints.java**: Contains all API endpoints
  - Auth: "/Auth"
  - Booking: "/booking"

#### `BaseClass.java`
- Base class for all test cases
- Sets up RestAssured base URI before each test
- Base URI: "https://restful-booker.herokuapp.com"

### `src/test/java/`

#### `CreateTokenTestCases.java`
Tests for authentication API
- **Check_Login_Valid_Credentials_P**: Positive test with valid credentials
- **Check_Login_Invalid_Credentials_N**: Negative test with invalid credentials
- **Check_Another_HTTPMethod_N**: Placeholder for HTTP method testing

#### `CreateBookingTestCases.java`
Tests for booking creation API
- **Check_Create_Booking_Valid_Data_P**: Positive test with valid booking data
- **Check_Create_Booking_Invalid_Data_N**: Negative test with invalid data (empty firstname)

#### `UpdateBookingTestCases.java`
Tests for booking update API
- **Check_Update_Booking_Valid_Data_P**: Positive test with authentication
  - Updates booking with valid data
  - Validates response deserialization
- **Check_Update_Booking_Invalid_Data_N**: Negative test without authentication
  - Expects 403 Forbidden status

## Usage Examples

### Basic Request
```java
new RequestBuilder()
    .contentType("application/json")
    .body(request)
    .post()
    .endpoint("/booking")
    .send()
    .statusCode(200);
```

### Request with Response Extraction
```java
CreateBookingResponse response = new RequestBuilder()
    .contentType("application/json")
    .body(request)
    .post()
    .endpoint("/booking")
    .send()
    .statusCode(200)
    .extractAs(CreateBookingResponse.class);
```

### Request with Authentication
```java
new RequestBuilder()
    .contentType("application/json")
    .accept("application/json")
    .authorization("Basic YWRtaW46cGFzc3dvcmQxMjM=")
    .body(request)
    .put()
    .endpoint("/booking/1")
    .send()
    .statusCode(200);
```

## Key Features

1. **Builder Pattern**: Clean, fluent API for request construction
2. **Chainable Validation**: Elegant response validation using method chaining
3. **POJO-Based Serialization**: Automatic request/response serialization
4. **Type-Safe**: Compiler-checked imports and references
5. **Reusable Components**: Common classes shared between request/response POJOs
6. **Documentation**: Comprehensive Javadoc for all classes and methods

## Dependencies

- RestAssured: API testing library
- TestNG: Test runner
- Jackson: JSON serialization/deserialization
- Selenium: Web driver (included for future expansion)

## Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=CreateBookingTestCases

# Run specific test method
mvn test -Dtest=CreateBookingTestCases#Check_Create_Booking_Valid_Data_P
```

## Best Practices

1. Test names follow pattern: `Check_<Feature>_<Scenario>_<P/N>`
   - P = Positive test
   - N = Negative test

2. POJOs are immutable through builder pattern injection

3. All API endpoints are centralized in ProjectEndPoints.java

4. Base URI is configured once in BaseClass.java

5. Test documentation includes expected behavior in Javadoc

