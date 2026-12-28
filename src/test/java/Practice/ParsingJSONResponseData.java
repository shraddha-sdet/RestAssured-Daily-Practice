package Practice;

import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ParsingJSONResponseData {
    @Test
    void testJsonResponse() {

        given()

                .when()
                .get("http://localhost:3000/store")

                .then()
                .statusCode(200)

                // Validate first book
                .body("book[0].title",
                        equalTo("The Alchemist"))

                // Validate fourth book
                .body("book[3].title",
                        equalTo("The Lord of the Rings"))

                // Validate author
                .body("book[3].author",
                        equalTo("J.R.R. Tolkien"))

                .log().all();
    }

    //approach 2
    @Test
    void testJsonResponse1() {

        Response res = given()
                .when()
                .get("http://localhost:3000/store");

        // Validate status code
        Assert.assertEquals(res.getStatusCode(), 200);

        // Validate response header
        Assert.assertTrue(
                res.getHeader("Content-Type").contains("application/json")
        );

        // Extract book title
        String bookname = res.jsonPath()
                .getString("book[3].title");

        // Validate book title
        Assert.assertEquals(
                bookname,
                "The Lord of the Rings"
        );

        System.out.println("Book name: " + bookname);
    }

    @Test
    void testJsonResponseBodyData() {

        Response res = given()
                .contentType("application/json")
                .when()
                .get("http://localhost:3000/store");

        // Convert response into JSONObject
        JSONObject jo = new JSONObject(res.asString());

        // Get book array
        JSONArray books = jo.getJSONArray("book");

        // Print all book titles
        for (int i = 0; i < books.length(); i++) {

            String bookTitle = books
                    .getJSONObject(i)
                    .getString("title");

            System.out.println(bookTitle);
        }
    }
}


