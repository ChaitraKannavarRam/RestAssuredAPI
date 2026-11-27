package com.chaitra;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;



@Test

public class ResponseObject{


    public  void getUsers() {

        Response response= RestAssured.given()
        .when()
        .get("https://reqres.in/api/users?page=2");

        int statusCode = response.getStatusCode();

System.out.println("Response =" + response.asString());

        System.out.println("Status code =" + statusCode);

        String firstName =
        response.jsonPath()
                .getString("data[0].first_name");
        
        String email =
        response.jsonPath()
        .getString("data[0].email");

        int id =
        response.jsonPath()
        .getInt("data[0].id");


System.out.println(firstName);
Assert.assertEquals(firstName,"Michael");

        
    }
}