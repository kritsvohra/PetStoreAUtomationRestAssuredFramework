package api.test;

import api.endpoints.Routes;
import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DataDrivenTests {

    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void test_PostUser(String userID, String userName, String fname, String lname, String useremail, String pwd, String ph){

        User userPaylaod = new User();
        userPaylaod.setId(Integer.parseInt(userID));
        userPaylaod.setUsername(userName);
        userPaylaod.setFirstName(fname);
        userPaylaod.setLastName(lname);
        userPaylaod.setEmail(useremail);
        userPaylaod.setPassword(pwd);
        userPaylaod.setPhone(ph);

        Response response = UserEndpoints.createUser(userPaylaod);

        Assert.assertEquals(response.getStatusCode(), 200);
    }

//    @Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
//    public void test_DeleteUserByName(String userName){
//
//        Response response = given().
//                contentType(ContentType.JSON).
//                pathParam("username",userName).
//                when().
//                delete(Routes.delete_url);
//
//        Assert.assertEquals(response.getStatusCode(), 200);
//    }
}
