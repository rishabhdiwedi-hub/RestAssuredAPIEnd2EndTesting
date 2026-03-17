package BookManagement;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;

public class GetBookDetails {

    public String getBook(String id) {

        RestAssured.baseURI = "https://rahulshettyacademy.com/";

        String response =
                given()
                        .queryParam("ID", id)
                        .header("Content-Type", "application/json")
                .when()
                        .get("Library/GetBook.php")
                .then()
                        .assertThat().statusCode(200)
                        .extract().response().asString();

        System.out.println("Selected Book Successfully: " + response);
        return response;
    }
}
