package base;

import org.testng.annotations.BeforeClass;

import config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiBaseTest {

	
	protected RequestSpecification requestSpec;
	
	@BeforeClass
	public void apiSetup() {
		RestAssured.baseURI = ConfigReader.getProperty("apiBaseUrl");
		
		requestSpec = RestAssured
						.given()
						.header("Content-Type","application/json");
	}
	
	
	
}
