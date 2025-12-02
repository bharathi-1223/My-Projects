package Tests_Task3;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class PetTest_Task3 {

	@Test
	public void petDetailsValidations() {
		given().baseUri("https://petstore.swagger.io/v2").when().get("/pet/89789").then().log().all().statusCode(200)
				.contentType(ContentType.JSON).body("name", equalTo("snoopie")).body("status", equalTo("pending"))
				.body("category.name", equalTo("dog"));
	}

	@Test
	public void userDetailsValidatio() {
		given().baseUri("https://jsonplaceholder.typicode.com").when().get("/users").then().log().all().statusCode(200)
				.contentType(ContentType.JSON).body("name", hasItem("Ervin Howell")).body("size()", greaterThan(3));

	}
	
	@Test
	public void user()
	{
		given().baseUri("https://jsonplaceholder.typicode.com").when().get("/users").then().log().all()
		.statusCode(200).contentType(ContentType.JSON).body("name", hasItem("Ervin Howell"))
		.body("size()", greaterThan(3)).body("name", equalTo("snoopie"));
	}
}
