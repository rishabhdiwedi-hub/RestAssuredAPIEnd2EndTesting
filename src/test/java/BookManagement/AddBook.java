package BookManagement;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class AddBook {

    public String addBook(String isbn, String aisle) {

        RestAssured.baseURI = "https://rahulshettyacademy.com/";

        String response =
                given()
                        .header("Content-Type", "application/json")
                        .body(files.payLoad.addNewBook(isbn, aisle))
                .when()
                        .post("Library/Addbook.php")
                .then()
                        .assertThat().statusCode(200)
                        .extract().response().asString();

        JsonPath js = new JsonPath(response);
        String id = js.get("ID");

        System.out.println("Book Added Successfully: " + id);
        return id;
    }
}