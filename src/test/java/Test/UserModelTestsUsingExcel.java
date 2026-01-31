package Test;

import Services.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.response.Response;
import jdk.jfr.Description;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payload.User;
import utilities.CreateData;
import utilities.DataProviders;

import java.util.HashMap;

import static routes.BaseUrl.baseUrl;
import static routes.UrlEndPoints.*;
import static routes.UrlEndPoints.deleteUserEndpoint;

public class UserModelTestsUsingExcel {
    UserService userService = new UserService();
    CreateData createData;
    User payload;
    public Logger logger;

    @BeforeClass
    public void setuo(){
        logger = LogManager.getLogger(this.getClass());
    }

    @Description("Check create user api")
    @Test(description = "Check create user api", groups = {"sanity", "regression"}, priority = 1, dataProvider = "UserData", dataProviderClass = DataProviders.class)
    public void testCreateUser(String userID, String userName, String firstName, String lastName, String email, String password,
                               String phone) throws JsonProcessingException {
        logger.info("-----------this is 1st test method --------------- ");
        HashMap header = new HashMap();
        header.put("Content-Type", "application/json");
        payload=new User();
        payload.setId(Integer.parseInt(userID));
        payload.setUsername(userName);
        payload.setFirstName(firstName);
        payload.setLastName(lastName);
        payload.setEmail(email);
        payload.setPassword(password);
        payload.setPhone(phone);
        payload.setUserStatus(1);
        Response response = userService.createUser(baseUrl, createUserEndpoint, header, payload);
        response.then().log().all();
    }

    @Test(priority = 2,dataProvider = "UserName",dataProviderClass = DataProviders.class)
    public void testGetUserDetails(String userName) {
        System.out.println("test 2 username is: " + userName);
        Response response = userService.getUserDetails(baseUrl, getUserEndpoint, userName);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3, dataProvider = "UserName",dataProviderClass = DataProviders.class)
    public void testUpdateUser(String userName) {
        HashMap header = new HashMap();
        header.put("Content-Type", "application/json");
        this.payload.setFirstName("Rushikesh");
        Response response = userService.updateUserDetails(baseUrl, updateUserEndpoint, header, userName, payload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println(payload.getFirstName());
    }


    @Test(priority = 4,dataProvider = "UserName",dataProviderClass = DataProviders.class)
    public void testDeleteuser(String userName) {
       // String username = this.payload.getUsername();
        Response deleteUserResponse = userService.deleteUser(baseUrl, deleteUserEndpoint, userName);
        deleteUserResponse.then().log().all();
        deleteUserResponse.then().statusCode(200);
    }


}
