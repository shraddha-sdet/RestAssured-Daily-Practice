import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestUsingPojo {

        @Test
        void testPostUsingJSON()
        {
            PojoPostRequest data=new PojoPostRequest();
            data.setName("Maya");
            data.setLocation("scotland");
            data.setPhone("123456");

            String CourseArr[]={"c","c++"};
            data.setCourses(CourseArr);


            given().contentType("application/json").body(data)
                    .when().post("http://localhost:3000/students")
                    .then().statusCode(201)
                    .body("location",equalTo("scotland"))
                    .body("phone",equalTo("123456"))
                    .body("courses[0]",equalTo("c"))
                    .body("courses[1]",equalTo("c++"))
                    .header("Content-Type","application/json")
                    .log().all();
        }
}
