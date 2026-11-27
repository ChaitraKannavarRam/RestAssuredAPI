package com.chaitra;

import org.testng.annotations.Test;

import com.chaitra.config.RequestSpecificationBuilder;
import com.chaitra.config.ResponseSpecificationBuilder;
import com.chaitra.models.CreateUserRequest;
import com.chaitra.models.CreateUserResponse;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ResponseSpecification { // Renamed class to avoid conflict with RestAssured's ResponseSpecification

    @Test // @Test annotation goes on the method, not the class
    public void testCreateUser() {
        CreateUserRequest request = new CreateUserRequest("Chaitra", "QA Automation Engineer");

        Response response = RestAssured
                .given(RequestSpecificationBuilder.getRequestSpecification())
                .body(request)
                .when()
                .post("/api/users");

        response.then()
                .spec(ResponseSpecificationBuilder.responseSpecification(201));

        CreateUserResponse responseBody = response.as(CreateUserResponse.class);
    }
}
