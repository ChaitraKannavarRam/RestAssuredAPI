# 🚀 Rest Assured Cheat Sheet (My Complete Revision Notes)

> **Goal:** One-page revision before interviews and while building projects.

---

# 1. Basic GET API

```java
Response response = RestAssured
        .given()
        .when()
        .get("https://reqres.in/api/users/2");
```

### Meaning

- `given()` → Prepare request
- `when()` → Execute request
- `get()` → Send GET request

---

# 2. POST API

```java
Response response = RestAssured
        .given()
        .header("Content-Type", "application/json")
        .body(requestBody)
        .when()
        .post("https://reqres.in/api/users");
```

### Meaning

- `header()` → Adds request header
- `body()` → Sends JSON body
- `post()` → Sends POST request

---

# 3. Response Object

```java
Response response
```

Stores everything returned by server.

Example:

```java
response.getStatusCode();

response.getBody().asString();

response.getTime();

response.getHeader("Content-Type");
```

---

# 4. Assertions

```java
Assert.assertEquals(response.getStatusCode(),200);

Assert.assertEquals(responseBody.getName(),"Chaitra");

Assert.assertTrue(response.getTime()<3000);
```

Used to verify actual vs expected.

---

# 5. Serialization (Java → JSON)

```java
CreateUserRequest request =
        new CreateUserRequest(
                "Chaitra",
                "QA");
```

Rest Assured converts Java object into JSON automatically.

Output:

```json
{
  "name":"Chaitra",
  "job":"QA"
}
```

---

# 6. Deserialization (JSON → Java)

```java
CreateUserResponse responseBody =
        response.as(CreateUserResponse.class);
```

Now use

```java
responseBody.getName();

responseBody.getJob();

responseBody.getId();
```

instead of JSON parsing.

---

# 7. POJO

Request POJO

```java
private String name;

private String job;
```

Response POJO

```java
private String id;

private String createdAt;
```

Purpose:

Java Object ⇄ JSON

---

# 8. Request Specification

Instead of repeating

```java
.header()

.contentType()

.baseUri()
```

Create

```java
RequestSpecificationBuilder
```

Usage

```java
given(
RequestSpecificationBuilder
.getRequestSpecification()
)
```

Advantages

- Common Headers
- Base URL
- Authentication
- Logging

One place.

---

# 9. Response Specification

Instead of writing

```java
.statusCode(200)

.contentType(JSON)
```

everywhere

Create

```java
ResponseSpecificationBuilder
```

Usage

```java
response.then()

.spec(
ResponseSpecificationBuilder
.responseSpecification(200,3000)
);
```

Checks

- Status Code
- Content Type
- Response Time

---

# 10. API Client Layer

Instead of

```java
given()

.when()

.post()
```

inside every test

Create

```java
UserApi.createUser(request);

UserApi.getUser(id);

UserApi.updateUser();

UserApi.deleteUser();
```

Tests become

```java
Response response =
UserApi.getUser(2);
```

---

# 11. Config Reader

config.properties

```properties
base.url=https://reqres.in

content.type=application/json

accept.type=application/json
```

Read

```java
ConfigReader
.getProperty("base.url")
```

Never hardcode URLs.

---

# 12. Token Manager

Instead of

```java
Bearer abc123
```

hardcoded

Create

```java
TokenManager.getToken();
```

Flow

```
Login API

↓

Extract Token

↓

Store Token

↓

Reuse Token
```

---

# 13. Authentication

Bearer Token

```java
.header(
"Authorization",
"Bearer " + token
)
```

or

```java
.addHeader(
"Authorization",
"Bearer " + token
)
```

---

# 14. Schema Validation

Dependency

```xml
json-schema-validator
```

Validation

```java
response.then()

.body(
matchesJsonSchemaInClasspath(
"schemas/user-schema.json"
)
);
```

Checks

- Required fields
- Data types
- JSON structure

---

# 15. Response Time Validation

Print

```java
response.getTime();
```

Milliseconds

```java
response.getTimeIn(TimeUnit.MILLISECONDS);
```

Validate

```java
response.then()

.time(lessThan(3000L));
```

---

# 16. Negative Testing

Examples

```
400 Bad Request

401 Unauthorized

403 Forbidden

404 Not Found

405 Method Not Allowed

409 Conflict

422 Validation Error

500 Internal Server Error
```

Example

```java
Response response =
UserApi.getUser(9999);

response.then()

.statusCode(404);
```

---

# 17. Contract Validation

Uses

```
openapi.yaml

swagger.json
```

Purpose

Verifies

- Endpoints
- Request Body
- Response Body
- Status Codes
- Authentication
- Required Fields

Difference

```
Schema Validation

↓

Checks JSON

Contract Validation

↓

Checks Entire API
```

---

# 18. Hamcrest Matchers

```java
lessThan(3000L)

equalTo("Chaitra")

containsString("QA")

notNullValue()

hasSize(5)
```

Used inside

```java
response.then().body(...)
```

---

# 19. HTTP Methods

```
GET

POST

PUT

PATCH

DELETE
```

---

# 20. Common Status Codes

```
200 OK

201 Created

202 Accepted

204 No Content

400 Bad Request

401 Unauthorized

403 Forbidden

404 Not Found

405 Method Not Allowed

409 Conflict

422 Unprocessable Entity

500 Internal Server Error
```

---

# 21. Framework Structure

```
src

main

   auth

      TokenManager

   client

      UserApi

   config

      RequestSpecificationBuilder

      ResponseSpecificationBuilder

   models

      Request POJOs

      Response POJOs

   utils

      ConfigReader

resources

   config.properties

test

   positive

   negative

resources

   schemas

   openapi
```

---

# 22. Interview Definitions (Remember These)

### Serialization

> Java Object → JSON

---

### Deserialization

> JSON → Java Object

---

### Request Specification

> Centralizes common request configuration such as Base URI, headers, authentication, logging, and content type.

---

### Response Specification

> Centralizes common response validations like status code, content type, and response time.

---

### API Client Layer

> Separates HTTP implementation from test logic, improving readability, maintainability, and reusability.

---

### Token Manager

> Logs in once, stores the token, and reuses it across authenticated API requests.

---

### Schema Validation

> Validates the response structure and data types against a JSON schema.

---

### Contract Validation

> Validates the API implementation against the OpenAPI/Swagger specification.

---

# ⭐ Enterprise Framework Flow (Most Important)

```
Test Class
      │
      ▼
UserApi (API Client)
      │
      ▼
Request Specification
      │
      ▼
Token Manager (if required)
      │
      ▼
Rest Assured
      │
      ▼
API Server
      │
      ▼
Response
      │
      ▼
Response Specification
      │
      ▼
POJO (Deserialization)
      │
      ▼
Assertions / Schema Validation
```





Q: Difference between .body() validation and extracting response?
Answer:
.body() is used for direct validation of response fields. Response extraction is used when we need to capture values from one API response and use them in another API request or perform complex validations.


## Header
.header("Content-Type", "application/json")

This tells the server:
"I'm sending JSON data."

Without this header, many APIs reject the request with 415 Unsupported Media Type.


## POJO POJO (Plain Old Java Object) classes.
In a real automation framework, we wouldn't hardcode the JSON as a string. We'd usually create a Java class (POJO) for the request and let Rest Assured serialize it into JSON automatically. That makes the code cleaner and easier to maintain.

 ## What is Serialization?

Good answer:
Serialization is the process of converting a Java object into JSON before sending it as an HTTP request. Rest Assured performs serialization automatically when we pass a POJO to the .body() method.

##  What is deserialization?

Answer:
Deserialization is the process of converting a JSON response into a Java object. In Rest Assured, this is done using response.as(ClassName.class), which maps the JSON fields to the corresponding variables in the POJO.

## A Request Specification is simply a reusable template for your HTTP requests.

## Request Specification:
Request Specification helps eliminate duplicate request configuration. Common settings such as the base URI, headers, content type, authentication, and logging are defined once and reused across all API tests, making the framework easier to maintain and update.

## Response Specification 
Response Specification centralizes common response validations, such as status code and content type. This reduces duplicate assertions across tests and makes the framework easier to maintain. If the expected behavior changes, the validation is updated in one place instead of in every test.


## API Client layer 
We created an API Client layer to separate business test logic from HTTP implementation. Test classes focus on the scenario, while the client class handles request construction, endpoints, and Rest Assured calls. This improves readability, reusability, and maintainability.

## Configuration 
such as base URLs, content types, credentials, and timeouts can vary between environments. By externalizing them into a properties file, the framework becomes more flexible and maintainable, allowing environment changes without modifying the source code.

## Token Manager 
A Token Manager centralizes authentication. It performs the login only when a token is unavailable or expired, stores the token, and reuses it for subsequent requests. This reduces duplicate code, improves execution speed, and makes the framework easier to maintain.

## JSON Schema Validation
JSON Schema Validation verifies the structure of an API response against a predefined schema. It ensures required fields, data types, and object hierarchy remain unchanged, helping detect API contract changes early.

## Q: How do you validate response time in Rest Assured?

A good answer:
Rest Assured provides response.then().time() and response.getTime() methods. In our framework, we centralize response time validation inside the Response Specification so every API automatically checks that it meets the expected SLA.

## Q: What negative scenarios do you automate for REST APIs?

A good answer:
I cover scenarios such as missing mandatory fields, invalid request payloads, unauthorized access, invalid or missing authentication tokens, resource not found, unsupported HTTP methods, duplicate resources, validation errors, and appropriate error response validation.

## Q: What is the difference between Schema Validation and Contract Validation?

A strong answer:
Schema Validation verifies the structure and data types of an API response. Contract Validation verifies that the API implementation conforms to the OpenAPI specification, including endpoints, request formats, response formats, required fields, status codes, and authentication requirements.

## Q: Why is OpenAPI Contract Validation useful?

A good answer:
It detects mismatches between the implemented API and the documented API early in the development lifecycle. This helps prevent breaking changes, keeps documentation accurate, and improves confidence during CI/CD deployments.




