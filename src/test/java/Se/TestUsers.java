package Se;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

//Write a REST Assured script to fetch all users and validate the response status code and content.
//Method: GET
//URL: https://jsonplaceholder.typicode.com/users
//Expected status: 200
//Go through hamcrust


public class TestUsers {
    @Test
    void testUserinfo()
    {
     Response res= given()
                .when().get("https://jsonplaceholder.typicode.com/users");

        Assert.assertEquals(res.getStatusCode(),200);
        Assert.assertEquals(res.contentType(),"application/json; charset=utf-8");





    }

    @Test
    public void getAllUsers() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(10))
                .body("name", hasItem("Leanne Graham"));

    }

    //Fetch a particular user using a path parameter and validate their name, email and city.
    //Method: GET
    //URL: https://jsonplaceholder.typicode.com/users/1
    //Expected status: 200

    @Test
    void userInfo()
    {
        given()
                .when().get("https://jsonplaceholder.typicode.com/users/1")
                .then()
.body("name", equalTo("Leanne Graham"))
            .body("email",equalTo("Sincere@april.biz"))

            .body("city",equalTo("Gwenborough"));

    }
}
