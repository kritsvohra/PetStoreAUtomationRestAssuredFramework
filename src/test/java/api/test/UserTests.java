package api.test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;

public class UserTests {
    Faker faker;
    User userPaylaod;

    @BeforeClass
    public void setupData(){
        faker = new Faker();
        userPaylaod = new User();

        userPaylaod.setId(faker.idNumber().hashCode());
        userPaylaod.setUsername(faker.name().username());
        userPaylaod.setFirstName(faker.name().firstName());
        userPaylaod.setLastName(faker.name().lastName());
        userPaylaod.setPhone(faker.phoneNumber().cellPhone());
        userPaylaod.setEmail(faker.internet().safeEmailAddress());
        userPaylaod.setPassword(faker.internet().password());

    }

    @Test(priority = 1)
    public void testPostUser(){

        Response response = UserEndpoints.createUser(userPaylaod);
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 2)
    public void testGetUserByName(){
        Response response = UserEndpoints.readUser(this.userPaylaod.getUsername());
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3)
    public void testUpdateUserByName(){

        // Update data using payload
        userPaylaod.setFirstName(faker.name().firstName());
        userPaylaod.setLastName(faker.name().lastName());
        userPaylaod.setEmail(faker.internet().safeEmailAddress());

        Response response = UserEndpoints.updateUser(userPaylaod, this.userPaylaod.getUsername());
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        // Checking data after update
        Response responseAfterUpdate = UserEndpoints.readUser(this.userPaylaod.getUsername());
        responseAfterUpdate.then().log().all().body("username", equalTo(this.userPaylaod.getUsername()));

        Assert.assertEquals(response.getStatusCode(), 200);

    }

    @Test(priority = 4)
    public void testDeleteUserByName(){
        Response response = UserEndpoints.deleteUser(this.userPaylaod.getUsername());
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
