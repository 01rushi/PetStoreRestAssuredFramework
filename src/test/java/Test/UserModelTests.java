package Test;

import Services.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payload.User;
import utilities.CreateData;

import java.util.HashMap;

import static routes.BaseUrl.baseUrl;
import static routes.UrlEndPoints.*;

public class UserModelTests {
    UserService userService = new UserService();
    CreateData createData;
    User payload;

    @Description("Check create user api")
    @Test(description = "Check create user api", groups = {"sanity", "regression"}, priority = 1)
    public void testCreateUser() throws JsonProcessingException {
        HashMap header = new HashMap();
        header.put("Content-Type", "application/json");
        createData = new CreateData();
        payload = createData.setupUserData();

        Response response = userService.createUser(baseUrl, createUserEndpoint, header, payload);
        response.then().log().all();
    }

    @Test(priority = 2)
    public void testGetUserDetails() {
        String username = this.payload.getUsername();
        System.out.println("test 2 username is: " + username);
        Response response = userService.getUserDetails(baseUrl, getUserEndpoint, username);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        //  System.out.println(response.jsonPath().get("firstName").toString());

    }

    @Test(priority = 3)
    public void testUpdateUser() {
        String username = this.payload.getUsername();
        HashMap header = new HashMap();
        header.put("Content-Type", "application/json");
        this.payload.setFirstName("Rushikesh");
        Response response = userService.updateUserDetails(baseUrl, updateUserEndpoint, header, username, payload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println(payload.getFirstName());
    }


    @Test(priority = 4)
    public void testDeleteuser() {
        String username = this.payload.getUsername();
        Response deleteUserResponse = userService.deleteUser(baseUrl, deleteUserEndpoint, username);
        deleteUserResponse.then().log().all();
        deleteUserResponse.then().statusCode(200);
    }

}
