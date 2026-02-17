
package com.example.api.common;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestApiHelper {

    public static Response get(RequestSpecification spec, String path) {
        return RestAssured
                .given()
                .when()
                .get(path)
                .then()
                .extract()
                .response();
    }

    public static Response get(RequestSpecification spec, String path, String[][] queryParams) {
        io.restassured.specification.RequestSpecification req = RestAssured.given().spec(spec);
        if (queryParams != null) {
            for (String[] kv : queryParams) {
                if (kv != null && kv.length == 2) {
                    req.queryParam(kv[0], kv[1]);
                }
            }
        }
        return req.when().get(path).then().extract().response();
    }

    public static void responseValidation(Response res, String... args) {
    }
}
