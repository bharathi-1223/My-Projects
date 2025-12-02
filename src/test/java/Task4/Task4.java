package Task4;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;

import java.io.File;
import java.util.List;

import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.*;

public class Task4 {
	@Test
	public void basicAPIHealthCheck() {
		given().baseUri("https://simple-books-api.glitch.me/books").when().get("/status").then().log().all().statusCode(200)
				.body("status", equalTo("OK"));
	}
	
	public void basicCheck() {
		given().baseUri("https://simple-books-api.glitch.me/books").when().get("/status")
		.then().log().all().statusCode(200).body("status", equalTo(200));
	}
	

	@Test
	public void retrieveListOfBooks() {
		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me/books").when()
				.get().then().log().all().statusCode(200).extract().response();

		List<String> titles = response.jsonPath().getList("name");
		List<String> types = response.jsonPath().getList("type");
		Assert.assertTrue(titles.size() > 0, "List contain more than 1 book");

		for (int i = 0; i < titles.size(); i++) {
			System.out.println("Title:" + titles.get(i) + " ,  " + "Type: " + types.get(i));
		}
	}

	
	public void listofbooks()
	{
		Response reponse = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me/books").when().get().then().log().all()
				.statusCode(200).extract().response();
		
		List<String> books = reponse.jsonPath().getList("name");
		List<String> types= reponse.jsonPath().getList("types");
		Assert.assertTrue(books.size()>0,"list contain more than 1 book");
		for(int i=0;i<books.size();i++)
		{
			System.out.println(books.get(i )  + types.get(i));
		}
	}
	
	@Test
	public void filterBookType() {

		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.queryParam("type", "fiction").when().get("/books").then().extract().response();
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("Books with Fiction Type: " + response.getBody().asString());

	}

	public void booktype()
	{
		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me").queryParam("type", "fiction")
				.when().get("/books").then().extract().response();
		Assert.assertEquals(response.getStatusCode(),200);
		System.out.println("Books with fiction type :" +response.getBody().asString());
	}
	
	@Test
	public void retrieveBookById() {
		int bookid = 1;
		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me").when()
				.pathParam("id", bookid).when().get("/books/{id}").then().statusCode(200).extract().response();
		int responseId = response.jsonPath().getInt("id");
		Assert.assertEquals(responseId, bookid);
		System.out.println(response.getBody().asString());
	}

	
	public void retrieveBookbyId()

	{
		int bookId=1;
		Response response=(Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.pathParam("id", bookId).when().get("/books/{id}").then().statusCode(200).extract().response();
		int responseId=response.jsonPath().getInt("id");
		Assert.assertEquals(responseId, bookId);
		System.out.println(response.getBody().asString());
	}
		@Test
	
	public void generateAccessToken() {
		File requestbody = new File("src/test/resources/accessToken.json");
		Response reponse = (Response) RestAssured.given().header("Content-Type", "application/json")
				.baseUri("https://simple-books-api.glitch.me").body(requestbody).when().post("/api-clients").then()
				.extract().response();
		int statusCode = reponse.getStatusCode();
		Assert.assertEquals(statusCode, 201);
		String accessToken = reponse.jsonPath().getString("accessToken");
		Assert.assertNotNull(accessToken);
		System.out.println("Access Token: " + accessToken);
	}

		public void accessToken()

		{
			File requestBody= new File("src/test/resources/accessToken.json");
			Response response=(Response) RestAssured.given().header("content-Tyep","application/json")
					.baseUri("https://simple-books-api.glitch.me").body(requestBody).when().post("/api-clients").then()
					.extract().response();
			int statusCode=response.getStatusCode();
			Assert.assertEquals(statusCode, 201);
			String accessToken=response.jsonPath().getString("accessToken");
			Assert.assertNotNull(accessToken);
			System.out.println("Access Token :" +accessToken);
					
		}
	@Test
	public void placeOrder() {
		File requestBody = new File("src/test/resources/book.json");
		String token = "4ee8d96ca67f9e917e5aacea74aa90b2ded8633ac5d47ef3c6a4a9d6425df65a";
		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.header("Content-Type", "application/json").header("Authorization", "Bearer " + token).body(requestBody)
				.when().post("/orders").then().extract().response();
		int statusCode = response.getStatusCode();
		Assert.assertEquals(statusCode, 201);
		String orderId = response.jsonPath().getString("orderId");
		System.out.println("OrderId: " + orderId);
	}

	@Test
	public void retrieveListOfOrders() {
		String token = "4ee8d96ca67f9e917e5aacea74aa90b2ded8633ac5d47ef3c6a4a9d6425df65a";
		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.header("Content-Type", "application/json").header("Authorization", "Bearer " + token).when()
				.get("/orders").then().extract().response();

		Assert.assertEquals(response.statusCode(), 200);

		System.out.println(response.getBody().asString());

	}

	@Test
	public void retrieveOrderDetailsById() {
		String token = "4ee8d96ca67f9e917e5aacea74aa90b2ded8633ac5d47ef3c6a4a9d6425df65a";
		String orderId = "tHkY5SSS_fSCeuj31U1Tq";
		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.pathParam("id", orderId).header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + token).when().get("/orders/{id}").then().extract().response();
		Assert.assertEquals(response.statusCode(), 200);
		String responseOrderId = response.jsonPath().getString("id");
		Assert.assertEquals(responseOrderId, orderId);
		System.out.println("Response Orderid: " + responseOrderId);

	}

	@Test
	public void updateOrder() {
		String token = "4ee8d96ca67f9e917e5aacea74aa90b2ded8633ac5d47ef3c6a4a9d6425df65a";
		String orderId = "tHkY5SSS_fSCeuj31U1Tq";
		File requestBody = new File("src/test/resources/orderupdate.json");
		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.header("Content-Type", "application/json").header("Authorization", "Bearer " + token).body(requestBody)
				.when().patch("/orders/" + orderId).then().extract().response();
		Assert.assertEquals(response.statusCode(), 204);

		Response updatedresponse = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.header("Authorization", "Bearer " + token).when().get("/orders/" + orderId).then().extract()
				.response();
		String updatedName = updatedresponse.jsonPath().getString("customerName");
		System.out.println(updatedName);

	}
	
	

	@Test
	public void deleteOrder() {
		String token = "4ee8d96ca67f9e917e5aacea74aa90b2ded8633ac5d47ef3c6a4a9d6425df65a";
		String orderId = "HYahIUg6INjgbDG8au0L7";
		Response response = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.header("Content-Type", "application/json").header("Authorization", "Bearer " + token).when()
				.delete("/orders/" + orderId).then().extract().response();
		Assert.assertEquals(response.statusCode(), 204);

		Response updatedresponse = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.header("Authorization", "Bearer " + token).when().get("/orders/" + orderId).then().extract()
				.response();
		Assert.assertEquals(updatedresponse.statusCode(), 404);

	}

	
	@Test
	public void errorValidation() {
		String token = "4ee8d96ca67f9e917e5aacea74aa90b2ded8633ac5d47ef3c6a4a9d6425df65a";
		String orderId = "HYahIUg6INjgbDG8au0L7999999999999";

		Response getOrderwithInvalidOrderIdresponse = (Response) RestAssured.given()
				.baseUri("https://simple-books-api.glitch.me").header("Authorization", "Bearer " + token).when()
				.get("/orders/" + orderId).then().extract().response();
		Assert.assertEquals(getOrderwithInvalidOrderIdresponse.statusCode(), 404);
		System.out.println(getOrderwithInvalidOrderIdresponse.getBody().asString());

		File requestBody = new File("src/test/resources/InvalidBookDetails.json");
		String token1 = "4ee8d96ca67f9e917e5aacea74aa90b2ded8633ac5d47ef3c6a4a9d6425df65a";
		Response responseOfInvalidBookId = (Response) RestAssured.given().baseUri("https://simple-books-api.glitch.me")
				.header("Content-Type", "application/json").header("Authorization", "Bearer " + token1)
				.body(requestBody).when().post("/orders").then().extract().response();
		Assert.assertEquals(responseOfInvalidBookId.statusCode(), 400);
		System.out.println(responseOfInvalidBookId.getBody().asString());

	}
}
