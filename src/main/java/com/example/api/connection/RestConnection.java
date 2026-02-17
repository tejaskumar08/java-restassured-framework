
package com.example.api.connection;

import com.example.api.common.CommonUtils;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.time.Duration;
import java.util.Properties;

public class RestConnection implements ConnectionFactoryInterface {
    private final Properties props;

    public RestConnection() {
        this.props = CommonUtils.loadProperties("application.properties");
    }
    @Override
    public RequestSpecification buildRequestSpec() {
        String baseUrl = props.getProperty("base.url", "");
        int connTimeout = Integer.parseInt(props.getProperty("connection.timeout.ms", "10000"));
        int readTimeout = Integer.parseInt(props.getProperty("read.timeout.ms", "10000"));

        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }
}
