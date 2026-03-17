package AutomationTesting.APITestingUsingRestAssured;
import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;		

public class BookManagementAPI {

	
	@Test(dataProvider = "BookData")
	public void addBook(String isbn, String aisle) {
		
		RestAssured.baseURI = "https://rahulshettyacademy.com/";
		
		//Add Book
		String response = 
		given().
				header("Content-Type", "application/json").
				body(files.payLoad.addNewBook(isbn,aisle)).
		when().
				post("Library/Addbook.php").
		then().
				assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js = new JsonPath(response);
		String id = js.get("ID");
		System.out.println("Book Added Successfully" +id);
		
		
		//Get Book Details
		String getBookDetails = 
				given()
						.queryParam("ID", id).header("Content-Type", "application/json").
				when()
						.get("Library/GetBook.php").
				then()
						.assertThat().statusCode(200).extract().response().asString();
		
		System.out.println("Selected Book Successfully" +getBookDetails);
		
		
		//Delete Book
		String deleteBookData = 
				given()
						.header("Content-Type", "text/plain").
						body(files.payLoad.deleteBook(id)).
				when().
						delete("Library/DeleteBook.php").
				then().
						assertThat().statusCode(200).extract().response().asString();
		
		System.out.println("Book Deleted Successfully" +deleteBookData);
		
	}
	
	
	@DataProvider(name = "BookData")
	public Object[][] getBookData() {
		
		return new Object[][] {{"INI","640"},{"AAB","935"}, {"BVC","576"} };
	}
		
	
	

}
