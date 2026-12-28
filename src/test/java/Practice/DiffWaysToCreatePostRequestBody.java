package Practice;

import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DiffWaysToCreatePostRequestBody {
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
