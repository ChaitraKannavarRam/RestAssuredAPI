package com.chaitra;

import com.chaitra.client.UserApi;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidationTest {

    @Test
    public void validateUserSchema() {

        Response response = UserApi.getUser(2);

        response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
    }
}