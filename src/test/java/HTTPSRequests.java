import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class HTTPSRequests {
int id;
    @Test(priority = 1)
    void  getUsers()
    {
        given()
                .when().get("https://reqres.in/api/users?page=2")
                .then().statusCode(200)
                .body("page",equalTo(2)).log().all();



    }
@Test(enabled=false)
    void createUser1()
    {
        HashMap data=new HashMap();
        data.put("name","pavan");
        data.put("job","trainer");

        given().contentType("application/json").body(data)
                .when().post("https://reqres.in/api/users")
                .then().statusCode(201).log().all();
    }

    @Test(priority = 2)
    void createUser()
    {
        HashMap data=new HashMap();
        data.put("name","pavan");
        data.put("job","trainer");

         id = given().contentType("application/json").body(data)
                .when().post("https://reqres.in/api/users").jsonPath().getInt("id");
//                .then().statusCode(201).log().all();
    }

    @Test(priority = 3,dependsOnMethods = {"createUser"})
    void updatUser()
    {
        HashMap data=new HashMap();
        data.put("name","john");
        data.put("job","teacher");
        given().contentType("application/json").body(data)
                .when().put("https://reqres.in/api/users/"+ id)
                .then().statusCode(200).log().all();

    }
    @Test(priority=4)
    void deleteUser()
    {
        given()
                .when().delete("https://reqres.in/api/users/" +id)
                .then().statusCode(204).log().all();
    }
}
