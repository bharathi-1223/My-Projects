package Task5;
import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;

import java.io.File;
import java.util.List;

import javax.naming.InitialContext;

import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.*;



public class Task5 {
	
	@Test
	public void getEmployeeCount()
	{
	
	Response response = (Response) RestAssured.given().baseUri("https://dummy.restapiexample.com/api/v1")
			.header("Accept","applicatoon/json").when().get("/employees")
			.then().statusCode(200).statusLine("HTTP/1.1 200 OK").header("Content-Type", containsString("application/json")).extract().response();
	int count=response.jsonPath().getList("data").size();
	System.out.println("count of Employees:" +count);
	System.out.println(response.asPrettyString());
	
   

}
	
	@Test 
	 public void CreateEmployee() throws InterruptedException
	 {
		 File requestBody= new File("src/test/resources/employeeDetails.json");
		 // get request for count of employee
		  Response getResponse = (Response) RestAssured.given().baseUri("https://dummy.restapiexample.com/api/v1")
					.header("Accept","applicatoon/json").when().get("/employees")
					.then().statusCode(200).statusLine("HTTP/1.1 200 OK").header("Content-Type", containsString("application/json")).extract().response();
			int intialCount=getResponse.jsonPath().getList("data").size();
			System.out.println("Intial Count of employees: " +intialCount);
			
			Thread.sleep(1000);
			
			//post request for create new employee
		Response postResponse=(Response) RestAssured.given().baseUri("https://dummy.restapiexample.com/api/v1")
				.body(requestBody).when().post("/create")
				.then().statusCode(200).extract().response();
		
		int postEmpId=postResponse.jsonPath().getInt("data.id");
		System.out.println("Employee created: " +postEmpId);
		
		//get request for new count of employees
		Thread.sleep(3000);
		
		Response getResponsenew = (Response) RestAssured.given().baseUri("https://dummy.restapiexample.com/api/v1")
				.header("Accept","applicatoon/json").when().get("/employees")
				.then().statusCode(200).statusLine("HTTP/1.1 200 OK").header("Content-Type", containsString("application/json")).extract().response();
		int updatedCount=getResponsenew.jsonPath().getList("data").size();
		System.out.println("Intial Count of employees: " +updatedCount);
		if(updatedCount==intialCount+1)
		{
			System.out.println("Employee count increase by one");
		}
		else
		{
			System.out.println("Employee count is not increased");
		}
		 
		
	 }
	
	
}
