package utilities;

import com.github.javafaker.Faker;
import payload.User;

public class CreateData {

    // --  create data for user creation model using faker class
    Faker faker;
    User userPayload;
    public User setupUserData(){
        faker = new Faker();
        userPayload = new User();
        userPayload.setId(1);//(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.internet().password(5,10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());

//        userPayload.setUsername("rushi.ambekar");
//        userPayload.setFirstName("rushikesh");
//        userPayload.setLastName("ambekar");
//        userPayload.setEmail("abc@abc.com");
//        userPayload.setPassword("asdfadf");
//        userPayload.setPhone("7385851081");
//        userPayload.setUserStatus(1);

        return  userPayload;
    }
}
