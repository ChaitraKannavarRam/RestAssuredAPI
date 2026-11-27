package com.chaitra;

import org.testng.annotations.Test;
import org.testng.Assert;

import com.chaitra.client.UserApi;
import com.chaitra.config.ResponseSpecificationBuilder;

import io.restassured.response.Response;
import java.util.concurrent.TimeUnit;

import static org.hamcrest.Matchers.lessThan;


public class getUsersTest {

    @Test
    public void getUser(){

        Response response =
                UserApi.getUser(2);

        response.then()
                .spec(ResponseSpecificationBuilder.responseSpecification(200));

        System.out.println(response.getTime());

        System.out.println(
        response.getTimeIn(TimeUnit.MILLISECONDS)
);

System.out.println(response.getTimeIn(TimeUnit.SECONDS));

System.out.println(response.getTimeIn(TimeUnit.MINUTES));
response.then()
        .time(lessThan(3000L));

long responseTime =
        response.getTime();

System.out.println(
        "Response Time : "
                + responseTime + " ms");
        Assert.assertTrue(responseTime < 3000);

    }

}