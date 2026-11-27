package com.chaitra.client;

import com.chaitra.config.RequestSpecificationBuilder;
import com.chaitra.models.CreateUserRequest;
import com.chaitra.models.LoginRequest;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserApi {

    public static Response createUser(CreateUserRequest request){

        return RestAssured
                .given(RequestSpecificationBuilder.getRequestSpecification())
                .body(request)
                .when()
                .post("/api/users");

    }

    public static Response getUser(int id){

    return RestAssured
            .given(RequestSpecificationBuilder.getRequestSpecification())
            .when()
            .get("/api/users/" + id);

}


    public static Response updateUser(int id, CreateUserRequest request){

    return RestAssured
            .given(RequestSpecificationBuilder.getRequestSpecification())
            .body(request)
            .when()
            .put("/api/users/" + id);

}


    public static Response deleteUser(int id){

    return RestAssured
            .given(RequestSpecificationBuilder.getRequestSpecification())
            .when()
            .put("/api/users/" + id);

}


public static Response login(LoginRequest request){

    return RestAssured
            .given(RequestSpecificationBuilder.getRequestSpecification())
            .body(request)
            .when()
            .post("/api/login");

}
}