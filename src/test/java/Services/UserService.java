package Services;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import payload.User;
import utilities.APIUtils;

import java.util.HashMap;

public class UserService {
    APIUtils apiUtils = new APIUtils();
    public Logger logger;


    public Response createUser(String baseUrl, String endPoint, HashMap headerMap, User payload) throws JsonProcessingException {
       // Response createUserResponse;
        logger = LogManager.getLogger(this.getClass());
        String url = baseUrl + endPoint;
       // System.out.println(url);
        logger.info("url:  " + url);
        Response createUserResponse = apiUtils.postRequest(url, headerMap, payload);
       return  createUserResponse;
    }

    public Response getUserDetails(String baseUrl, String endPoint, String username){

        String url = baseUrl + endPoint;
        System.out.println(url);

        Response getUserResponse = apiUtils.getRequest(url, username);
        return  getUserResponse;
    }

    public Response updateUserDetails(String baseUrl, String endPoint, HashMap headers, String username, User payload){
        String url = baseUrl + endPoint;
        System.out.println(url);

        Response updateUserResponse = apiUtils.putRequest(url,headers,username, payload);
        return  updateUserResponse;

    }

    public Response deleteUser(String baseUrl,String endPoint,String username){
        String url = baseUrl + endPoint;
        System.out.println(url);
        Response deleteUserResponse = apiUtils.deleteRequest(url,username);
        return deleteUserResponse;
    }
}
