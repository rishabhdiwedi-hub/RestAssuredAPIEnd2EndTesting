package AutomationTesting.APITestingUsingRestAssured;
import io.restassured.RestAssured;                    
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;			
import static org.hamcrest.Matchers.*;					

import org.testng.Assert;

public class BasicAPITesting {
	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://rahulshettyacademy.com";    
							//Add Place (Post Request)
		String response = 	given().										
									queryParam("key", "qaclick123").header("Content-Type", "application/json") .body(files.payLoad.addPlace())
							.when()
									.post("maps/api/place/add/json")            
							.then()
									.assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", equalTo("Apache/2.4.52 (Ubuntu)"))
									.extract().response().asString();
		System.out.println(response);
		
		JsonPath js = new JsonPath(response);
		String placeId = js.getString("place_id");
		System.out.println(placeId);
		
							//Update Place
							String UpdateAddress = "121, Kalyanpur, Kanpur";
							given()
									.queryParam("key", "qaclick123").header("Content-Type", "application/json")
									.body("{\r\n"
											+ "\"place_id\":\""+placeId+"\",\r\n"
											+ "\"address\":\""+UpdateAddress+"\",\r\n"
											+ "\"key\":\"qaclick123\"\r\n"
											+ "}").
							when().put("/maps/api/place/update/json").
							then().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated"));
							
							
							//Get Place
	String getPleaceResponse = given()
									.queryParam("place_id", placeId).queryParam("key", "qaclick123").header("Content-Type", "application/json").
							   when()
									.get("/maps/api/place/get/json").
							   then()
									.assertThat().statusCode(200).body("address", equalTo(UpdateAddress)).extract().response().asString();
	
	JsonPath js_getPleaseResponse = new JsonPath(getPleaceResponse);
	String actualAddress = js_getPleaseResponse.getString("address");
	System.out.println(actualAddress);
	Assert.assertEquals(UpdateAddress, actualAddress);
									
	}				
				
}
