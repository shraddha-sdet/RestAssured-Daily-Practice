package Practice;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class Day_01_getCookieInfo {
@Test
    void getCookieInfo()
    {
        Response Res= given()
                .when().get("https://www.google.com/");

        String AEC=Res.getCookie("AEC");
        System.out.println(AEC);

        Map<String,String> CookiesList= Res.getCookies();

        for(String key : CookiesList.keySet())
        {
            String keyvalue = Res.getCookie(key);
            System.out.println("for key-" +key + " value is " + keyvalue);
        }
    }
}
