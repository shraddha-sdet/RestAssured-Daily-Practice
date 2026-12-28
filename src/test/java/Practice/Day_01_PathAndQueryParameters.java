package Practice;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Day_01_PathAndQueryParameters

{
    @Test
    void Day_01_PathAndQueryParameters()
    {
        given().pathParam("MyPath", "Users").queryParam("page",2).queryParam("Id",2)
                .when().get("https://reqres.in/api/{MyPath}")
                .then().statusCode(401).log().all();
    }
}
