package serializationAndDeserialization;
import static io.restassured.RestAssured.given;

import java.util.List;

import POJO.WebAutomation;
import POJO.api;
import POJO.getCourse;
import io.restassured.path.json.JsonPath;

public class oAuthAPITesting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String apiResponse = 
		given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
			   .formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
			   .formParam("grant_type", "client_credentials")
			   .formParam("scope", "trust").
	    when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		
		System.out.println(apiResponse);
		
		JsonPath js = new JsonPath(apiResponse);
		String access_token = js.getString("access_token");
		
		getCourse gc = 
		given()
				.queryParam("access_token", access_token).when()
				.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(getCourse.class);	
		
		System.out.println(gc.getLinkedIn());
		System.out.println(gc.getInstructor());
		System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());
		
		List<api> apiCours = gc.getCourses().getApi();
		for(int i=0; i<apiCours.size(); i++)
		{
			if(apiCours.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
			{
				System.out.println(apiCours.get(i).getPrice());
			}
		}
		
		
		List<WebAutomation> webAutomationCourse = gc.getCourses().getWebAutomation();
		for(int j=0; j<webAutomationCourse.size(); j++)
		{
			System.out.println(webAutomationCourse.get(j).getCourseTitle());
		}

		
	}

}
