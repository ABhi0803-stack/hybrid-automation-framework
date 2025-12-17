package tests.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.ApiBaseTest;
import io.restassured.response.Response;
import utils.TokenManager;

public class UserApiTest extends ApiBaseTest {
	
	@Test
	public void getUserTest() {
		
		String token = TokenManager.getToken();
		
		Response response = requestSpec
								.header("Authorization","Bearer" + token)
								.get("/api/users/2");
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertNotNull(response.jsonPath().get("data.id"));
	}

}
