package utilities;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.gson.Gson;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.logging.log4j.Logger;
import payload.User;
import java.util.HashMap;
import static io.restassured.RestAssured.*;

public class APIUtils {


    public  Response postRequest(String postUrl, HashMap headerMap, User payload) throws JsonProcessingException {
//        System.out.println(payload.getId() + " " + payload.getUsername() + " " + payload.getFirstName() +" "
//                +payload.getLastName() + " " + payload.getEmail() + " " + payload.getPhone() + " " + payload.getPassword() + " " + payload.getUserStatus());

//        ObjectMapper mapper = new ObjectMapper();
//        String jsonString = mapper.writeValueAsString(payload); // Converts POJO to JSON string
//        System.out.println("Payload to be sent: " + jsonString);

        Gson gson = new Gson();
        String jsonPayload = gson.toJson(payload);
        System.out.println("Payload to be sent: " + jsonPayload);

        Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body("["+jsonPayload+"]")// .contentType("application/json").accept(ContentType.JSON)
                .when().post(postUrl);

        return response;
    }

    public Response getRequest(String getUrl, String userName) {
        Response response = given().pathParam("username", userName)
                .when().get(getUrl);
        return response;
    }

    public Response putRequest(String putUrl, HashMap headerMap, String userName, User payload) {
        Response response = given().headers(headerMap).contentType("application/json").accept(ContentType.JSON)
                .pathParams("username",userName)
                .body(payload).when().put(putUrl);
        return response;
    }

    public Response deleteRequest(String deleteUrl, String userName) {
        Response response = given().pathParam("username", userName)
                .when().delete(deleteUrl);

        return response;
    }


}
