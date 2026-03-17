package SpaceBuilder;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import POJO.addPlace;
import POJO.location;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;


public class spaceBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.baseURI = "https://rahulshettyacademy.com/";
		
		addPlace place = new addPlace();
		place.setAccuracy(60);
		place.setAddress("E-145, Kaluanpur, Kanpur");
		place.setLanguage("Hindi-Eng");
		location loc = new location();
		loc.setLat(26.491097626385734);
		loc.setLng(80.24887453749989);
		place.setLocation(loc);
		place.setName("Harish Verma");
		place.setPhone_number("(+91)-9812342134");
		List<String> typ = new ArrayList<String>();
		typ.add("Bar Shop");
		typ.add("General Store");
		typ.add("Sweet Shop");
		place.setTypes(typ);
		place.setWebsite("https://rahulshettyacademy.com");
		
		
		RequestSpecification request = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
								.addQueryParam("key", "qaclick123").build();
		
		ResponseSpecification respSep	= new ResponseSpecBuilder().expectStatusCode(200)
								.expectContentType(ContentType.JSON).build();
		
		RequestSpecification resp = given().spec(request).body(place);
		
		Response placeAPIResponse = resp.when().post("maps/api/place/add/json").then().spec(respSep).extract().response();
		String APIResponse = placeAPIResponse.asString();
		System.out.println(APIResponse);
		
		
		
		

	}

}
