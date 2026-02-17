
package com.example.api.connection;

import io.restassured.specification.RequestSpecification;

public interface ConnectionFactoryInterface {
    RequestSpecification buildRequestSpec();
}
