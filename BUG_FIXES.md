# Bug Fixes Report - Lab6-RestAssured

## Overview
This document details all bugs found and fixed in the Lab6-RestAssured project after implementing the Builder pattern.

---

## Bugs Fixed

### 1. **Jackson Serialization: Incorrect Getter/Setter Naming**
**Severity**: HIGH
**Location**: 
- `Pojo/RequestClass/CreateTokenRequest.java`
- `Pojo/ResponseClass/CreateTokenResponse.java`

**Problem**:
The getter/setter methods did not follow JavaBean naming conventions:
```java
// BEFORE (WRONG)
private String username;
public String getusername() { ... }
public void setusername(String username) { ... }

// BEFORE (WRONG)
private String token;
public String gettoken() { ... }
public void settoken(String token) { ... }
```

Jackson uses reflection to map JSON properties to POJO fields. When the getter/setter names don't match the JavaBean convention (e.g., `getUsername` for field `username`), deserialization fails silently or maps to wrong fields.

**Solution**:
Renamed all getter/setter methods to follow proper JavaBean conventions:
```java
// AFTER (CORRECT)
private String username;
public String getUsername() { ... }
public void setUsername(String username) { ... }

// AFTER (CORRECT)
private String token;
public String getToken() { ... }
public void setToken(String token) { ... }
```

**Impact**: Fixes JSON serialization/deserialization for authentication tokens.

---

### 2. **Missing Default Constructors in POJO Classes**
**Severity**: HIGH
**Location**: All POJO classes
- `Pojo/RequestClass/CreateTokenRequest.java`
- `Pojo/RequestClass/CreateBookingRequest.java`
- `Pojo/RequestClass/UpdateBookingRequest.java`
- `Pojo/ResponseClass/CreateTokenResponse.java`
- `Pojo/ResponseClass/CreateBookingResponse.java`
- `Pojo/ResponseClass/UpdateBookingResponse.java`
- `Pojo/CommonClass/BookingDates.java`

**Problem**:
POJO classes did not have explicit default (no-argument) constructors. While Java provides an implicit default constructor, it's a best practice to explicitly define one. More importantly, Jackson requires either a default constructor or the @JsonCreator annotation for proper deserialization.

**Solution**:
Added explicit default constructors to all POJO classes:
```java
/**
 * Default constructor for Jackson deserialization
 */
public CreateTokenRequest() {
}
```

**Impact**: Ensures reliable JSON deserialization by Jackson.

---

### 3. **Missing Null Validation in Builder Classes**
**Severity**: MEDIUM
**Location**:
- `Builder/RequestBuilder.java`
- `Builder/ResponseValidator.java`

**Problems**:

#### 3a. ResponseValidator Constructor
No validation for null Response object:
```java
// BEFORE (MISSING VALIDATION)
public ResponseValidator(Response response) {
    this.response = response;
}
```

#### 3b. RequestBuilder Methods
No validation for null/empty parameters:
```java
// BEFORE (NO VALIDATION)
public RequestBuilder endpoint(String endpoint) {
    this.endpoint = endpoint;
    return this;
}

public RequestBuilder contentType(String contentType) {
    this.requestSpec.contentType(contentType);
    return this;
}
```

#### 3c. ResponseValidator Extract Methods
No validation for JSONPath parameters:
```java
// BEFORE (NO VALIDATION)
public String extractAsString(String path) {
    return response.jsonPath().getString(path);
}
```

**Solutions**:

All methods now include proper null/empty checks:
```java
// AFTER (WITH VALIDATION)
public ResponseValidator(Response response) {
    if (response == null) {
        throw new IllegalArgumentException("Response object cannot be null");
    }
    this.response = response;
}

public RequestBuilder endpoint(String endpoint) {
    if (endpoint == null || endpoint.isEmpty()) {
        throw new IllegalArgumentException("Endpoint cannot be null or empty");
    }
    this.endpoint = endpoint;
    return this;
}

public String extractAsString(String path) {
    if (path == null || path.isEmpty()) {
        throw new IllegalArgumentException("Path cannot be null or empty");
    }
    return response.jsonPath().getString(path);
}
```

**Impact**: 
- Prevents NullPointerExceptions at runtime
- Provides clear error messages when invalid data is passed
- Makes debugging easier

---

### 4. **Missing Validation in RequestBuilder.execute()**
**Severity**: MEDIUM
**Location**: `Builder/RequestBuilder.java`

**Problem**:
The endpoint validation only checked for null, not for empty strings:
```java
// BEFORE (INCOMPLETE CHECK)
if (endpoint == null) {
    throw new IllegalArgumentException("Endpoint must be set before executing the request");
}
```

**Solution**:
Enhanced validation to check for both null and empty strings:
```java
// AFTER (COMPLETE CHECK)
if (endpoint == null || endpoint.isEmpty()) {
    throw new IllegalArgumentException("Endpoint must be set before executing the request");
}
```

**Impact**: Prevents sending requests to empty endpoints.

---

### 5. **Inconsistent Test Method Calls**
**Severity**: MEDIUM
**Location**: `CreateTokenTestCases.java`

**Problem**:
Test methods called the old setter names:
```java
// BEFORE (WRONG)
request.setusername("admin");
request.setpassword("password123");
```

**Solution**:
Updated to match new getter/setter naming conventions:
```java
// AFTER (CORRECT)
request.setUsername("admin");
request.setPassword("password123");
```

**Impact**: Tests now properly set authentication credentials.

---

## Summary of Changes

### Files Modified: 10
1. `Pojo/RequestClass/CreateTokenRequest.java` - Fixed getter/setter + added constructor
2. `Pojo/RequestClass/CreateBookingRequest.java` - Added default constructor
3. `Pojo/RequestClass/UpdateBookingRequest.java` - Added default constructor
4. `Pojo/ResponseClass/CreateTokenResponse.java` - Fixed getter/setter + added constructor
5. `Pojo/ResponseClass/CreateBookingResponse.java` - Added default constructor
6. `Pojo/ResponseClass/UpdateBookingResponse.java` - Added default constructor
7. `Pojo/CommonClass/BookingDates.java` - Added default constructor
8. `Builder/RequestBuilder.java` - Added null/empty validation to all methods
9. `Builder/ResponseValidator.java` - Added null/empty validation
10. `CreateTokenTestCases.java` - Updated method calls to match new naming

### Total Bugs Fixed: 5 Major Categories
- 2 HIGH severity bugs (Serialization issues)
- 3 MEDIUM severity bugs (Validation and consistency)

---

## Testing Recommendations

1. **Test Serialization**: Run authentication tests to verify token serialization works
2. **Test Validation**: Pass null/empty values to builder methods to verify exceptions
3. **Test Deserialization**: Run booking tests to verify response deserialization works
4. **Integration Tests**: Run full test suite to ensure all tests pass

---

## Best Practices Applied

1. ✅ Explicit default constructors for POJOs
2. ✅ JavaBean naming conventions (getXxx/setXxx)
3. ✅ Comprehensive null/empty validation
4. ✅ Clear error messages for debugging
5. ✅ Consistent naming across codebase
6. ✅ Proper documentation in Javadoc

---

## Future Prevention

To prevent similar bugs:
1. Use IDE inspections to catch missing constructors
2. Enable Jackson annotations for explicit property mapping (if needed)
3. Use code review to validate naming conventions
4. Add unit tests for builder pattern validation
5. Run static analysis tools (SpotBugs, SonarQube) before commits


