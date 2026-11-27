package com.chaitra;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.chaitra.models.CreateUserRequest;
import com.chaitra.models.CreateUserResponse;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class CreatePOstUserTest {

    @Test
    public void createUser() {

      CreateUserRequest request =
              new CreateUserRequest("Chaitra", "QA Automation Engineer");


     Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .post("https://reqres.in/api/users");


        CreateUserResponse responseBody =
        response.as(CreateUserResponse.class);

System.out.println(responseBody.getId());
System.out.println(responseBody.getName());

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 201);

        Assert.assertEquals(response.jsonPath().getString("name"), "Chaitra");

        Assert.assertEquals(response.jsonPath().getString("job"), "QA Automation Engineer");

        String id = response.jsonPath().getString("id");
        String createdAt = response.jsonPath().getString("createdAt");

        System.out.println("User ID : " + id);
        System.out.println("Created At : " + createdAt);

        System.out.println(responseBody.getName());

System.out.println(responseBody.getJob());

System.out.println(responseBody.getId());

System.out.println(responseBody.getCreatedAt());

Assert.assertEquals(
        responseBody.getName(),
        "Chaitra");

Assert.assertEquals(
        responseBody.getJob(),
        "QA Automation Engineer");

Assert.assertNotNull(
        responseBody.getId());

Assert.assertNotNull(
        responseBody.getCreatedAt());
    }
}