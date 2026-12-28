package Practice;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestUsingExternalJson {

    @Test
    void testExternalJSON() throws FileNotFoundException {
        File f=new File(".\\body.json");
         FileReader fr=new FileReader(f);
        JSONTokener jt=new JSONTokener(fr);


        JSONObject data=new JSONObject(jt);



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

