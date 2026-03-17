package JiraAPITesting;

import static io.restassured.RestAssured.given;

import java.io.File;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;	

public class CreateBug {

	public static void main(String[] args) {
	
	RestAssured.baseURI = "https://rishabhdiwedi.atlassian.net/";
	
	String createBugResponse = 
	given().header("Content-Type","application/json")
		   .header("Authorization", files.payLoad.authorization())
		   .body(files.payLoad.createBug()).
    when()
    	   .post("rest/api/3/issue").
    then()
    	   .assertThat().statusCode(201).contentType("application/json").extract().asString();
	
	JsonPath js = new JsonPath(createBugResponse);
	String bugID = js.getString("id");
	
	System.out.println(bugID);
	
	
	//Add Attachment 
	
	String addAttachmentResponse = 
	given()
			.pathParam("key", bugID)
			.header("X-Atlassian-Token","no-check")
			.header("Authorization", files.payLoad.authorization())
			.multiPart("file",new File("C:\\Users\\lenovo\\Downloads\\Bill_2.jpeg")).
	 when()		
			.post("rest/api/3/issue/{key}/attachments").
	 then()
			.assertThat().statusCode(200).extract().asString();
	
	JsonPath js1 = new JsonPath(addAttachmentResponse);
	String addAttachment = js1.getString("accountId");
	System.out.println(addAttachment);
	
    
	
	
	
	
}
}
