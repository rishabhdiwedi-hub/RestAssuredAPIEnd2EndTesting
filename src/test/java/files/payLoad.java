package files;

public class payLoad {

	
	public static String addPlace() {
		return "{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": -38.383494,\r\n"
				+ "    \"lng\": 33.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \"Frontline house\",\r\n"
				+ "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ "  \"address\": \"29, side layout, cohen 09\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"shoe park\",\r\n"
				+ "    \"shop\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n"
				+ "}";
	}
	
	public static String coursePrice() {
		return "{\r\n"
				+ "\"dashboard\": {\r\n"
				+ "\"purchaseAmount\": 910,\r\n"
				+ "\"website\": \"rahulshettyacademy.com\"\r\n"
				+ "},\r\n"
				+ "\"courses\": [\r\n"
				+ "{\r\n"
				+ "\"title\": \"Selenium Python\",\r\n"
				+ "\"price\": 50,\r\n"
				+ "\"copies\": 6\r\n"
				+ "},\r\n"
				+ "{\r\n"
				+ "\"title\": \"Cypress\",\r\n"
				+ "\"price\": 40,\r\n"
				+ "\"copies\": 4\r\n"
				+ "},\r\n"
				+ "{\r\n"
				+ "\"title\": \"RPA\",\r\n"
				+ "\"price\": 45,\r\n"
				+ "\"copies\": 10\r\n"
				+ "}\r\n"
				+ "]\r\n"
				+ "}";
	}

	
	public static String addNewBook(String isbn, String aisle) {
		
		return "{\r\n"+"\"name\":\"Learn Appium Automation with Java\",\r\n"
				+ "\"isbn\":\""+isbn+"\",\r\n"
				+ "\"aisle\":\""+aisle+"\",\r\n"
				+ "\"author\":\"John foer\"\r\n"
				+ "}";
		
	}
	
	
	public static String deleteBook(String id) {
		
		return "{\r\n"
				+ "\"ID\" : \""+id+"\"\r\n"
				+ "}";
		
	}
	
	
	public static String createBug() {
		
		return "{\r\n"
				+ "    \"fields\": {\r\n"
				+ "       \"project\":\r\n"
				+ "       {\r\n"
				+ "          \"key\": \"SCRUM\"\r\n"
				+ "       },\r\n"
				+ "       \"summary\": \"WebSite items are not working, testing through RestAssured\",\r\n"
				+ "       \"issuetype\": {\r\n"
				+ "          \"name\": \"Bug\"\r\n"
				+ "       }\r\n"
				+ "   }\r\n"
				+ "}";
	}
	
	public static String authorization() {
		return "Basic cmlzaGFiaC5kaXdlZGkucmRAZ21haWwuY29tOkFUQVRUM3hGZkdGMHlUN1ZTLURVX3pUVXlzenBEZ185ZTltaksyTFFfdk1lLTNmUkJ4MzExMC1iTGRDOE5QdG5sMUFZYjhpaURvOG85cnZONGJMOHNKVjJpemZBUFg5QllXRkxGbmZ2R0xLeTAwSXNMSW5LVUFOVF9lOERGa01qV3Z1YW1wblJubXdMUjFHclpxdEZIQ29rd2xaNG9qQ2Rqa1hjUmFjZDRkdm9maEJOY3ozVEZfUT1GRkQyM0Y0Mg==";
	}
	
	
	
}
