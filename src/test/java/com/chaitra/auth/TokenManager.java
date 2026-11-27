package com.chaitra.auth;

import com.chaitra.client.UserApi;
import com.chaitra.models.LoginRequest;
import com.chaitra.models.LoginResponse;

import io.restassured.response.Response;

public class TokenManager {

    private static String token;

    public static String getToken(){

        if(token == null){

            LoginRequest request =
                    new LoginRequest(
                            "eve.holt@reqres.in",
                            "cityslicka"
                    );

            Response response =
                    UserApi.login(request);

            LoginResponse loginResponse =
                    response.as(LoginResponse.class);

            token = loginResponse.getToken();

        }

        return token;

    }

}