package Practice;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class CookieDemo
{
    @Test
    void Cookie()
    {
        Response res =given()
                .when().get("https://www.google.com/")
                ;

        // Get single cookie

        String cookieValue = res.getCookie("AEC");

        System.out.println("AEC Cookie: " + cookieValue);

        // Get all cookies
        Map<String, String> cookies = res.getCookies();

        // Print all cookies
        for (String key : cookies.keySet()) {

            String value = res.getCookie(key);

            System.out.println(key + " : " + value);
    }
}

    @Test
    void getHeaders() {

        given()

                .when()
                .get("https://www.google.com/")

                .then()
                .header("Content-Type",
                        equalTo("text/html; charset=ISO-8859-1"))
                .log().headers();
    }

    @Test
    void getHeaders1() {

        Response res = given()
                .when()
                .get("https://www.google.com/");

        // Get single header
        String headerValue =
                res.getHeader("Content-Type");

        System.out.println(
                "Content-Type: " + headerValue
        );

        // Get all headers
        Headers myHeaders = res.getHeaders();

        // Print all headers
        for (Header hd : myHeaders) {

            System.out.println(
                    hd.getName() + " : " + hd.getValue()
            );
        }
    }

    public static class DiffWaysToCreatePostRequestBody {
        @Test(priority=1)
        void testPostUsingHashMap()
        {
            HashMap data=new HashMap();
            data.put("name","Scott");
            data.put("location","france");
            data.put("phone","123456");

            String CourseArr[]={"c","c++"};
            data.put("Courses",CourseArr);


            given().contentType("application/json").body(data)
                    .when().post("http://localhost:3000/students")
                    .then().statusCode(201)
                    .body("location",equalTo("france"))
                    .body("phone",equalTo("123456"))
            .body("Courses[0]",equalTo("c"))
            .body("Courses[1]",equalTo("c++"))
                    .header("Content-Type","application/json")
                    .log().all();
        }

        @Test(priority=2)
        void testDelete()
        {
            given()
                    .when().delete("http://localhost:3000/students/wQoh7Skq6zk")
                    .then().statusCode(200);
        }
    }

    public static class JsonTest {
        public static void main(String[] args) {

            JSONObject data = new JSONObject();

            data.put("name", "Scott");
            data.put("location", "France");
            data.put("phone", "123456");

            System.out.println(data.toString(4));
        }
    }
}
