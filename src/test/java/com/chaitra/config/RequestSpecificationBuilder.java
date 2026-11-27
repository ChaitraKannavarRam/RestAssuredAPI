package com.chaitra.config;

import com.chaitra.auth.TokenManager;
import com.chaitra.utils.ConfigReader;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationBuilder {

    public static RequestSpecification getRequestSpecification() {

        return new RequestSpecBuilder()

        .setBaseUri(ConfigReader.getProperty("base.url"))

        .setContentType(ConfigReader.getProperty("content.type"))

        .setAccept(ConfigReader.getProperty("accept.type"))
        .log(LogDetail.ALL)

        .build();
    }

    public static RequestSpecification authenticatedRequest() {

    return new RequestSpecBuilder()
            .setBaseUri(
                    ConfigReader.getProperty("base.url")
            )
            .setContentType(
                    ConfigReader.getProperty("content.type")
            )
            .setAccept(
                    ConfigReader.getProperty("accept.type")
            )
            .addHeader(
                    "Authorization",
                    "Bearer " + TokenManager.getToken()
            )
            .build();
}

}