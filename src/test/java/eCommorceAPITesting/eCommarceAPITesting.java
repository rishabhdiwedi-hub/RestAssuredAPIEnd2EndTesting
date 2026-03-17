package eCommorceAPITesting;

import static io.restassured.RestAssured.given;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import eComPOJO.createOrderPOJO;
import eComPOJO.loginReqPOJO;
import eComPOJO.loginRespnsPOJO;
import eComPOJO.orderDetailsPOJO;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;


public class eCommarceAPITesting {

	public static void main(String[] args) {
		
	  //Login API
	  RequestSpecification rqstResp	= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			  												  .setContentType(ContentType.JSON).build();
	  loginReqPOJO login = new loginReqPOJO();
	  login.setUserEmail("responsibalrishabh@gmail.com");
	  login.setUserPassword("Rishabh@2026");
	  
	  RequestSpecification loginAPI = given().spec(rqstResp).body(login);
	  
	  loginRespnsPOJO loginResponse = loginAPI.when().post("/api/ecom/auth/login")
	  									.then().assertThat().statusCode(200).extract().response().as(loginRespnsPOJO.class);
	  
	  String token = loginResponse.getToken();
	  System.out.println(token);
	  String userID = loginResponse.getUserId();
	  System.out.println("UserID: " +userID);
	  
	  //Add Product
	  RequestSpecification addProduct	= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				  .addHeader("Authorization", token).build();
	  
	  RequestSpecification addProdAPI = 
	  given().spec(addProduct).param("productName", "Core Java")
	  						  .param("productAddedBy", userID)
	  						  .param("productCategory", "fashion")
	  						  .param("productSubCategory", "shirts")
	  						  .param("productPrice", "11500")
	  						  .param("productDescription", "Core Java Book")
	  						  .param("productFor", "women")
	  						  .multiPart("productImage", new File("C:\\Users\\lenovo\\Downloads\\Python.png"));
	  
	  String addProdResponse = addProdAPI.when().post("/api/ecom/product/add-product")
	  			.then().assertThat().statusCode(201).extract().response().asString();
	  
	  JsonPath js = new JsonPath(addProdResponse);
	  String prodID = js.getString("productId");
	  String mesg = js.getString("message");
	  
	  System.out.println("New Porduct Added: "+prodID);
	  System.out.println(mesg);
	  
	  //Create Order
	  RequestSpecification createOrder	= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			  .addHeader("Authorization", token).setContentType(ContentType.JSON).build();
	  
	  orderDetailsPOJO orderDetails = new orderDetailsPOJO();
	  orderDetails.setCountry("India");
	  orderDetails.setProductOrderedId(prodID);
	  System.out.println("Order Created successfully: "+prodID);
	  
	  List<orderDetailsPOJO> orderDetailsList = new ArrayList<orderDetailsPOJO> ();
	  orderDetailsList.add(orderDetails);
	  
	  createOrderPOJO createOdr = new createOrderPOJO();
	  createOdr.setOrders(orderDetailsList);
	  
	  RequestSpecification creatOrderReqst =  given().spec(createOrder).body(createOdr);
	  String orderRequest = creatOrderReqst.when().post("/api/ecom/order/create-order")
	  				 .then().assertThat().statusCode(201).extract().response().asString();
	  
	  JsonPath js1 = new JsonPath(orderRequest);
	  String orderNo = js1.getString("orders").replace("[", "").replace("]", "");
	  String orderProductId = js1.getString("productOrderId").replace("[", "").replace("]", "");
	  String orderMesg = js1.getString("message");
	  
	  System.out.println("Order ID: "+orderNo);   //This i have to pass in deleteAPI
	  System.out.println("ProductID: "+orderProductId);
	  System.out.println(orderMesg);
	  
	  if(prodID.equalsIgnoreCase(orderProductId))
	  {
		  System.out.println("Same product are added");
	  }
	  else
	  {
		  System.out.println("Product are not same");
	  }
	  
	  //Delete Product
	  RequestSpecification deleteProduct	= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
              .addHeader("Authorization", token).setContentType(ContentType.JSON).build();
	  
      RequestSpecification deleteProductReqst =  given().spec(deleteProduct).pathParam("productID", prodID);
	  
	  String deleteProductdetails = deleteProductReqst.when().delete("/api/ecom/product/delete-product/{productID}").
			  						then().extract().response().asString();
	  
	  JsonPath js3 = new JsonPath(deleteProductdetails);
	  String productDeletemsg = js3.getString("message");
	  System.out.println(productDeletemsg);
	  
	  
	  //Delete Order
	  RequestSpecification deleteOrder	= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			                                  .addHeader("Authorization", token).setContentType(ContentType.JSON).build();
	  
	  
	  RequestSpecification deleteOrderReqst =  given().spec(deleteOrder).pathParam("orderNo", orderNo);
	  
	  String deleteorderdetails = deleteOrderReqst.when().delete("/api/ecom/order/delete-order/{orderNo}").
			  						then().extract().response().asString();
	  
	  JsonPath js2 = new JsonPath(deleteorderdetails);
	  String deletemesg = js2.getString("message");
	  System.out.println(deletemesg);
	  
	  Assert.assertEquals("Orders Deleted Successfully", deletemesg);
	  
	  
	}

}
