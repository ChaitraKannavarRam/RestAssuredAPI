package com.chaitra;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.chaitra.client.UserApi;
import com.chaitra.config.ResponseSpecificationBuilder;
import com.chaitra.models.CreateUserRequest;
import  com.chaitra.models.CreateUserResponse;

import io.restassured.response.Response;

public class createUserTest{
@Test
public void createUserTest() {

    CreateUserRequest request =
            new CreateUserRequest(
                    "Chaitra",
                    "QA Automation Engineer");

    Response response =
            UserApi.createUser(request);

    response.then()
            .spec(ResponseSpecificationBuilder.responseSpecification(201));

    CreateUserResponse responseBody =
            response.as(CreateUserResponse.class);

    Assert.assertEquals(responseBody.getName(),"Chaitra");

}
}