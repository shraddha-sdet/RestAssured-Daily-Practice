package Practice;

import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;


public class TestUsingJsonLibrary {
    @Test
    void testPostUsingJSON()
    {
        JSONObject data=new JSONObject();
        data.put("name","Maya");
        data.put("location","scotland");
        data.put("phone","123456");

        String CourseArr[]={"c","c++"};
        data.put("Courses",CourseArr);


        given().contentType("application/json").body(data.toString())
                .when().post("http://localhost:3000/students")
                .then().statusCode(201)
                .body("location",equalTo("scotland"))
                .body("phone",equalTo("123456"))
                .body("Courses[0]",equalTo("c"))
                .body("Courses[1]",equalTo("c++"))
                .header("Content-Type","application/json")
                .log().all();
    }
}
