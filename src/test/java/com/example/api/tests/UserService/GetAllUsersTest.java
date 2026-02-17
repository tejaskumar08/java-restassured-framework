
package com.example.api.tests.UserService;

import com.example.api.common.APIConstants;
import com.example.api.common.RestApiHelper;
import com.example.api.connection.RestConnection;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetAllUsersTest {

    @Test(description = "Validate list users returns 200 and has data (reqres.in demo)")
    public void getAllUsers_shouldReturn200_withNonEmptyData() {
        RestConnection restConnection = new RestConnection();
        RequestSpecification spec = restConnection.buildRequestSpec();
        Response res = RestApiHelper.get(spec, APIConstants.USERS_GET_ALL, new String[][] { {"page", "2"} });

        Assert.assertEquals(res.getStatusCode(), 200, "Status code");
        int page = res.jsonPath().getInt("page");
        Assert.assertEquals(page, 2, "Page should be 2");
        int size = res.jsonPath().getList("data").size();
        Assert.assertTrue(size > 0, "Users list should not be empty");
    }
}
