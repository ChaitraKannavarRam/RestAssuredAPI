package com.chaitra;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ResponseExtraction {

    @Test
    public void RE() {

        Response response
                = RestAssured
                        .given()
                        .when()
                        .get("https://reqres.in/api/users?page=2");

        int statusCode = response.getStatusCode();

        System.out.println("Status Code : " + statusCode);

        String firstName
                = response.jsonPath()
                        .getString("data[0].first_name");

        System.out.println("First Name : " + firstName);

        String email
                = response.jsonPath()
                        .getString("data[0].email");
        int id
                = response.jsonPath()
                        .getInt("data[0].id");

    }

}
