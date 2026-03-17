package serializationAndDeserialization;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;
import POJO.addPlace;
import POJO.location;

public class deSerialization {
	
	public static void main(String[] args) {
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
	
		addPlace p = new addPlace();
        p.setAccuracy(50);
        location l = new location();
        l.setLat(-38.383494);
        l.setLng(33.427362);
        p.setLocation(l);
        p.setAddress("29, side layout, cohen 09");
        p.setLanguage("French-IN");
        p.setName("Frontline house");
        p.setPhone_number("(+91) 983 893 3937");
        List<String> myList = new ArrayList<String>();
        myList.add("shoe park");
        myList.add("shop");
        p.setTypes(myList);
        p.setWebsite("http://google.com");

	Response res = 
	given()
		.queryParam("key", "qaclick123")
		.body(p).
	when()
		.post("/maps/api/place/add/json").
	then()
		.assertThat().statusCode(200).extract().response();
	
	String responseString = res.asString();
	System.out.println(responseString);

}
}
