package Practice;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PathAndQueryParameters {

    @Test
    void testPathAndQueryParameter()
    {
        given().pathParams("Mypath","users").queryParams("page",2)
                .when().get("https://reqres.in/api/{Mypath}")
                .then().statusCode(200).log().all();
    }
}
