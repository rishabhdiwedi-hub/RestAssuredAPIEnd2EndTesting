package BookManagement;
import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;
public class DeleteBook {

    public String deleteBook(String id) {

        RestAssured.baseURI = "https://rahulshettyacademy.com/";

        String response =
                given()
                        .header("Content-Type", "text/plain")
                        .body(files.payLoad.deleteBook(id))
                .when()
                        .delete("Library/DeleteBook.php")
                .then()
                        .assertThat().statusCode(200)
                        .extract().response().asString();

        System.out.println("Book Deleted Successfully: " + response);
        return response;
    }
}
