package com.chaitra;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.chaitra.config.RequestSpecificationBuilder;
import com.chaitra.models.CreateUserRequest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RequestSpecificationBuilderTest {

    @Test
    public void createUser() {

      CreateUserRequest request =
              new CreateUserRequest("Chaitra", "QA Automation Engineer");


Response response = RestAssured
        .given(RequestSpecificationBuilder.authenticatedRequest())
        .body(request)
        .when()
        .post("/api/users");


        Assert.assertEquals(response.getStatusCode(), 201);

    }
}