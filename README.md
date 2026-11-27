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