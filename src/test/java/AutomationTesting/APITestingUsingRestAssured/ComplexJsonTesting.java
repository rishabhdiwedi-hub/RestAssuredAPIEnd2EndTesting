package AutomationTesting.APITestingUsingRestAssured;

import java.util.stream.IntStream;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class ComplexJsonTesting {

	public static void main(String[] args) {

		JsonPath js = new JsonPath(files.payLoad.coursePrice());

		// Print No of courses returned by API
		int noOfCourses = js.getInt("courses.size()");
		System.out.println(noOfCourses);

		// Print Purchase Amount
		int purchaseAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println(purchaseAmount);

		
		// Print Title of the first course
		String firstTitle = js.getString("courses[0].title");
		System.out.println(firstTitle);

		
		// Print All course titles and their respective Prices
		for (int i = 0; i < noOfCourses; i++) {
			String getCoursesTitles = js.getString("courses[" + i + "].title");
			int getCoursePrice = js.getInt("courses[" + i + "].price");
			System.out.println(getCoursesTitles);
			System.out.println(getCoursePrice);
		}

		
		// Print no of copies sold by RPA Course
		int noOfCopies = IntStream.range(0, noOfCourses)
				.filter(c -> js.getString("courses[" + c + "].title").equalsIgnoreCase("RPA"))
				.map(c -> js.getInt("courses[" + c + "].copies")).findFirst().orElse(0);
		System.out.println("No of copies sold by RPA Course: " + noOfCopies);

		// Verify if Sum of all Course prices matches with Purchase Amount
		int totalCoursePrice = IntStream.range(0, noOfCourses).map(s -> js.getInt("courses[" + s + "].price")).sum();
		System.out.println("Total Course Price: " + totalCoursePrice);

		int totalCopies = IntStream.range(0, noOfCourses).map(s -> js.getInt("courses[" + s + "].copies")).sum();
		System.out.println("Total Copies Sold: " + totalCopies);

		int totalAmount = IntStream.range(0, noOfCourses)
				.map(s -> js.getInt("courses[" + s + "].price") * js.getInt("courses[" + s + "].copies")).sum();
		System.out.println("Total course amount Price: " + totalAmount);

		
		// Verify if Sum of all Course prices matches with Purchase Amount
		Assert.assertEquals(purchaseAmount, totalAmount);
		if (purchaseAmount == totalAmount) {
			System.out.println("Sum of all Course prices matches with Purchase Amount");
		} else {
			System.out.println("Sum of all Course prices does not match with Purchase Amount");
		}

	}

}
