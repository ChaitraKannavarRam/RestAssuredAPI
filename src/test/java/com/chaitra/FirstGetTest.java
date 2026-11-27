package com.chaitra;

import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class FirstGetTest{

    @Test

    public void getUsers(){

        RestAssured.
                given()
                .when()
                .get("https://reqres.in/api/users?page=2")
                .then()
                .statusCode(200)
                .statusLine("HTTP/1.1 200 OK")
                .body("page", equalTo(2))
                .body("per_page", equalTo(6))
                .body("data[0].email", equalTo("michael.lawson@reqres.in"))
                .log().all();
    }

}

