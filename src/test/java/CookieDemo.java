import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.internal.RestAssuredResponseOptionsImpl;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;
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

}
