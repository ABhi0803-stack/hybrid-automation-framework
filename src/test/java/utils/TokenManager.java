package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class TokenManager {
	
	
	public static String getToken() {
		
		String token= RestAssured
						.given()
						.contentType(ContentType.JSON)
						.body("{\n"
								+ "\"email\":\"cityslicka\",\n"
										+ "\"password\":\"pistol\"\n"+"}")
						.post("/api/login")
						.then()
						.extract()
						.path("token");
		
		return token;
	}

}
